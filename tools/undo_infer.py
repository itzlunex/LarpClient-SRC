#!/usr/bin/env python3
"""
Inverse of infer_rename_map.py's apply pass. For each mapped
stem/new pair, replace `new.Type_X` and `new.staticCall(` back to
`stem.Type_X` / `stem.staticCall(` ONLY when `new` does not own
`Type_X` (and only on contexts that look like the aggressive rewrites).
"""
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
JAVA_ROOT = ROOT / "src" / "main" / "java" / "lol" / "lunexsolutions"

sys.path.insert(0, str(ROOT / "tools"))
from infer_rename_map import build_old_stem_map, find_class  # type: ignore

CLASS_DECL = re.compile(
    r"^\s*(?:public\s+|final\s+|abstract\s+|sealed\s+|non-sealed\s+|static\s+)*"
    r"(class|interface|enum|record)\s+([A-Za-z_$][\w$]*)",
    re.MULTILINE,
)
INNER_TYPE = re.compile(
    r"(?:^|[\s\{\;])(?:public|protected|private|static|final|abstract|sealed|non-sealed|\s)*"
    r"(class|interface|enum|record)\s+(Type_[A-Za-z0-9_]+)"
)


def ownership() -> dict[str, set[str]]:
    """Map: class name -> set of inner Type_* it declares."""
    m: dict[str, set[str]] = {}
    for p in JAVA_ROOT.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        decl = CLASS_DECL.search(text)
        if not decl:
            continue
        outer = decl.group(2)
        inners = {mm.group(2) for mm in INNER_TYPE.finditer(text)}
        m[outer] = inners
    return m


def main() -> int:
    mapping = build_old_stem_map()
    owns = ownership()

    # Expand to the same effective mapping used by the apply pass.
    effective: dict[str, str] = {}
    for old, new in mapping.items():
        effective[old] = new
        if old and old[0].isupper():
            effective[old[0].lower() + old[1:]] = new

    changed_files = 0
    for p in JAVA_ROOT.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        new_text = text
        for old, new in effective.items():
            # new.Type_Y where new doesn't own Type_Y -> revert
            for mm in list(re.finditer(rf"\b{re.escape(new)}\.(Type_[A-Za-z0-9_]+)", new_text)):
                inner = mm.group(1)
                if inner not in owns.get(new, set()):
                    new_text = new_text.replace(f"{new}.{inner}", f"{old}.{inner}")
        if new_text != text:
            p.write_text(new_text, encoding="utf-8")
            changed_files += 1
    print(f"reverted files: {changed_files}")
    return 0


if __name__ == "__main__":
    sys.exit(main())

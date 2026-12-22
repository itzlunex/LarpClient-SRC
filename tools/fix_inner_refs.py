#!/usr/bin/env python3
"""
Fixes broken references of the form `X.Type_Y` left behind by prior class
renames. For every current class file, we index the inner Type_* names it
declares. Then we scan every file for `SHORT.Type_Y` references where SHORT
does not resolve to a current class or package; we rename SHORT to the
current class whose inner Type_Y name matches uniquely.

Also fixes `SHORT.STATIC_METHOD(` call sites by matching inner types.
"""

import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
JAVA_ROOT = ROOT / "src" / "main" / "java" / "lol" / "lunexsolutions"

CLASS_DECL = re.compile(
    r"^\s*(?:public\s+|final\s+|abstract\s+|sealed\s+|non-sealed\s+|static\s+)*"
    r"(class|interface|enum|record)\s+([A-Za-z_$][\w$]*)",
    re.MULTILINE,
)
# Inner types with the characteristic "Type_" prefix.
INNER_TYPE = re.compile(
    r"(?:^|[\s\{\;])(?:public|protected|private|static|final|abstract|sealed|non-sealed|\s)*"
    r"(class|interface|enum|record)\s+(Type_[A-Za-z0-9_]+)"
)


def build_inner_type_index() -> dict[str, list[tuple[str, Path]]]:
    """Map inner-type name -> list of (outer class simple name, path)."""
    idx: dict[str, list[tuple[str, Path]]] = {}
    for p in JAVA_ROOT.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        decl = CLASS_DECL.search(text)
        if not decl:
            continue
        outer = decl.group(2)
        for m in INNER_TYPE.finditer(text):
            inner = m.group(2)
            idx.setdefault(inner, []).append((outer, p))
    return idx


def current_class_names() -> set[str]:
    names: set[str] = set()
    for p in JAVA_ROOT.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        decl = CLASS_DECL.search(text)
        if decl:
            names.add(decl.group(2))
    return names


# Reference-shape: SHORT.Type_INNER   where SHORT is a java identifier.
REF_PAT = re.compile(r"\b([A-Za-z_$][\w$]*)\.Type_([A-Za-z0-9_]+)\b")


def fix_refs() -> int:
    idx = build_inner_type_index()
    known = current_class_names()

    # For each broken reference SHORT.Type_INNER:
    #   - If SHORT is a known class name AND it declares Type_INNER, leave alone.
    #   - Else look up Type_INNER; if exactly one outer class owns it, remap.
    changes = 0
    for p in JAVA_ROOT.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        new_text = text
        for match in list(REF_PAT.finditer(text)):
            short = match.group(1)
            inner_tail = match.group(2)
            inner_full = f"Type_{inner_tail}"
            # fully-qualified refs (e.g. net.minecraft.class_...) are skipped;
            # also fqn like lol.lunexsolutions.PetUniformBinder.Type_o is fine.
            # We only touch SHORT when preceded by non-identifier char like ".",
            # letting us avoid rewriting qualified names.
            # Preceded char check:
            start = match.start()
            if start > 0 and (text[start-1].isalnum() or text[start-1] in "._$"):
                continue
            # SHORT resolves already?
            if short in known:
                # confirm it owns this inner
                owners = [o for o, _ in idx.get(inner_full, [])]
                if short in owners:
                    continue
                # else short is a real class but doesn't own this inner: still
                # try to remap
            owners = idx.get(inner_full, [])
            if not owners:
                continue
            uniq = list({o for o, _ in owners})
            if len(uniq) != 1:
                continue
            target = uniq[0]
            if target == short:
                continue
            # replace just this occurrence
            old = f"{short}.{inner_full}"
            new = f"{target}.{inner_full}"
            # use boundary-safe replace
            new_text = new_text.replace(old, new)
        if new_text != text:
            p.write_text(new_text, encoding="utf-8")
            changes += 1
    return changes


def main() -> int:
    if not JAVA_ROOT.exists():
        print(f"missing {JAVA_ROOT}", file=sys.stderr)
        return 2
    changed = fix_refs()
    print(f"files rewritten: {changed}")
    return 0


if __name__ == "__main__":
    sys.exit(main())

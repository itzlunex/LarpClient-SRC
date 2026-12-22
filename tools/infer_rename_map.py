#!/usr/bin/env python3
"""
Infer the OLD obfuscated stem -> NEW class name mapping by scanning current
sources for obfuscated method names that embed the old stem.

Decompilers emit methods like `IAsU_Type_o(...)` meaning "returns U.Type_o".
The LETTERS right before `_Type_` encode the old outer class stem. We harvest
those from every current class body: the OWNER of such a method is the new
class name for the old stem.

We then rewrite every `OLD.Type_X` and `OLD.STATIC_CALL(` across the tree.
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

# Method name hint shapes:
#   [a-z]As{STEM}_Type_{inner}(...)   where STEM is the old outer class stem.
#   STEM is 1-3 letters, usually starting uppercase.
HINT = re.compile(
    r"\b[a-zA-Z]As([A-Z][A-Za-z0-9]{0,3})_Type_([A-Za-z0-9]+)\b"
)


def find_class(text: str) -> str | None:
    m = CLASS_DECL.search(text)
    return m.group(2) if m else None


def build_old_stem_map() -> dict[str, str]:
    """Map old stem -> new class simple name."""
    # old_stem -> {new_class: count}
    votes: dict[str, dict[str, int]] = {}
    for p in JAVA_ROOT.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        cls = find_class(text)
        if not cls:
            continue
        for m in HINT.finditer(text):
            stem = m.group(1)
            if stem == cls:
                continue
            votes.setdefault(stem, {})
            votes[stem][cls] = votes[stem].get(cls, 0) + 1
    # pick the winner per stem
    mapping: dict[str, str] = {}
    for stem, cls_votes in votes.items():
        winner = max(cls_votes.items(), key=lambda kv: kv[1])
        if winner[1] >= 1:
            mapping[stem] = winner[0]
    return mapping


def apply_mapping(mapping: dict[str, str]) -> int:
    """Rewrite OLD.Type_X and OLD.CALL( style references.

    We try BOTH the inferred stem case AND its lowercased form, because the
    decompiler renders the class name in lower case at reference sites (e.g.
    `u.Type_o`) while the method hints embed it in Pascal case (`IAsU_Type_o`).
    Longest keys first so `Bp` is matched before `B`."""
    # Build an effective mapping that includes lowercased-first-char variants.
    effective: dict[str, str] = {}
    for old, new in mapping.items():
        effective[old] = new
        # lower-case first letter: Aq -> aq, U -> u, Bp -> bp
        if old and old[0].isupper():
            lc = old[0].lower() + old[1:]
            if lc not in effective:
                effective[lc] = new
    keys_sorted = sorted(effective.keys(), key=len, reverse=True)
    changes = 0
    for p in JAVA_ROOT.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        new_text = text
        for old in keys_sorted:
            new = effective[old]
            # `OLD.Type_` references
            pat1 = re.compile(rf"(?<![A-Za-z0-9_\.$]){re.escape(old)}\.(Type_[A-Za-z0-9_]+)")
            new_text = pat1.sub(rf"{new}.\1", new_text)
            # `OLD.staticOrInstanceCall(`
            pat2 = re.compile(
                rf"(?<![A-Za-z0-9_\.$]){re.escape(old)}\.([a-zA-Z_][\w$]*\s*\()"
            )
            new_text = pat2.sub(rf"{new}.\1", new_text)
            # `new OLD(` or `new OLD<` references
            pat3 = re.compile(rf"(?<!\w)new\s+{re.escape(old)}(?=\s*[\(<\[])")
            new_text = pat3.sub(f"new {new}", new_text)
            # extends OLD / implements OLD
            pat6 = re.compile(rf"(\b(?:extends|implements)\s+){re.escape(old)}\b")
            new_text = pat6.sub(rf"\1{new}", new_text)
        if new_text != text:
            p.write_text(new_text, encoding="utf-8")
            changes += 1
    return changes


def main() -> int:
    if not JAVA_ROOT.exists():
        print(f"missing {JAVA_ROOT}", file=sys.stderr)
        return 2
    mapping = build_old_stem_map()
    print(f"inferred {len(mapping)} old-stem -> new-class entries")
    for k, v in sorted(mapping.items()):
        print(f"  {k}  ->  {v}")
    changes = apply_mapping(mapping)
    print(f"files rewritten: {changes}")
    return 0


if __name__ == "__main__":
    sys.exit(main())

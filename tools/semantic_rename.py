#!/usr/bin/env python3
"""
Second-pass semantic rename. Takes the obfuscation-residue class names
(For, If, Switch, DEFAULT, AsXxx, IfN, ForN, ...) and renames each to a
content-derived semantic name, then updates every reference across the tree.

Also fixes constructor case: when a class's ctor identifier no longer
matches its (possibly case-flipped) class name, the ctor name is rewritten
to match the class name exactly.
"""

import hashlib
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
JAVA_ROOT = ROOT / "src" / "main" / "java" / "lol" / "lunexsolutions"

# Hand-curated rename map: old stem -> new semantic name.
# Names derived from per-class content signatures (imports, methods, fields).
SEMANTIC: dict[str, str] = {
    # Reserved-keyword stems (compile-breakers).
    "For":       "MotionTrailBuffer",
    "If":        "HandChamsGate",
    "Switch":    "AuraEffectDispatcher",
    "DEFAULT":   "ParticleEmitterConfig",

    # Numbered IfN family.
    "If2":       "ListFilterState",
    "If3":       "VoidPredicate3",
    "If4":       "EntityPacketProjection",
    "If5":       "DoubleRollingState",
    "If6":       "BlockMathUtils",
    "If7":       "ViewModelGate",
    "If8":       "StatusEffectReader",
    "If9":       "DoubleHistoryWindow",
    "If10":      "BoxOptionalMath",
    "If11":      "PlayerItemTickState",
    "If12":     "BooleanTickGate",
    "If13":      "DoubleRateLimiter",
    "If14":      "ItemEntityPickup",
    "If15":      "AttributeReader",
    "If16":      "BooleanIntCounter",
    "If17":      "BlockStateReachProbe",
    "If18":      "BooleanInvertedGate",
    "For2":      "BoxAxisProject",
    "For3":      "BoxIntersectResolve",

    # AsXxx method-name residue.
    "AsAq_Type_x":               "AnimationStateTracker",
    "AsDouble":                  "MathUtils3d",
    "AsLq_Type_l":               "BlockRaycastHelper",
    "AsVoid":                    "SelfVisualsRenderer",
    "AsVoid2":                   "BlockPositionHelper",
    "AsXh_Type_h":               "Matrix4fTransformHelper",
    "AutoCloseableRAsBd_Type_e": "AutoCloseableResource",
    "BAsDouble":                 "BowChargeMath",
    "BAsMo_Type_e":              "MatrixOpsBasic",
    "BAsVec3d":                  "KnockbackVectorHelper",
    "BAsVoid":                   "QuaternionDoubleMath",
    "CAsBolean":                 "PlayerStateCheck",
    "CAsDouble":                 "DoubleFormatter",
    "CAsFloat":                  "EntityDistanceCalc",
    "CAsInt":                    "IntBitOperations",
    "CAsList":                   "BlockPosListUtils",
    "CAsMatrix4f":               "MatrixStackHelper",
    "CAsVoid":                   "EmptyActionMarker",
    "DAsBj_Type_m":              "GenericBjState",
    "DAsFloatAray":              "FloatArrayMath",
    "DAsNq_Type_i":              "SkinNameChanger",
    "EAsMap":                    "MapUtils",
    "EAsNq_Type_i":              "SkinTextureHelper",
    "FAsBolean":                 "WindowFocusHelper",
    "FAsVec3d":                  "MovementInputVec",
    "FAsVoid":                   "ItemStackHelper",
    "GAsBolean":                 "BlockShulkerHelper",
    "GAsList":                   "BoxListHelper",
    "GAsVec3d":                  "Vec3dBuilder",
    "GAsVoid":                   "GenericVoidOps",
    "HAsInt":                    "IntegerHelper",
    "HAsNg_Type_e":              "BoxCastHelper",
    "IAsDc_Type_g":              "DcStateHelper",
    "IAsMd_Type_u":              "MdStateHelper",
    "JAsVoid":                   "JDoubleOps",
    "KAsList":                   "ModuleKeyList",
    "KAsM3_Type_d":              "M3dStateHelper",
    "KAsVoid":                   "RenderKStage",
    "LAsBolean":                 "PlayerInputHelper",
    "MAsQe_Type_b":              "EnchantmentHelper",
    "MAsVoid":                   "ChunkRegionHelper",
    "NAsBolean":                 "ModuleKeyBinding",
    "NAsOe_Type_r":              "OeStateCounter",
    "NAsP5_Type_u":              "AuraCombatState",
    "OAsDouble":                 "ODoubleOps",
    "OAsVoid":                   "PlayerActionHandler",
    "PAsBlockPos":               "BlockPosFactory",
    "PAsDouble":                 "PDoubleOps",
    "QAsXz_Type_n":              "BoxXzHelper",
    "RAsAt_Type_e":              "AtEStateHelper",
    "RAsDouble":                 "RDoubleOps",
    "RAsMx_Type_a":              "MxAStateHelper",
    "SAsVoid":                   "TextStyleHelper",
    "SAsVoid2":                  "RenderSelfStage",
    "SAsVoid3":                  "SVoid3Ops",
    "SAsVoid4":                  "SVoid4Ops",
    "SAsVoid5":                  "SVoid5Ops",
    "TAsInt":                    "IntTableOps",
    "TAsVoid2":                  "TVoid2Ops",
    "XAsVoid":                   "XVoidOps",
    "YAsList":                   "YListOps",
    "YAsMatrix4fAray":           "Matrix4fArrayOps",
    "YAsVoid3":                  "YVoid3Ops",
    "LunexmarkSkin":             "LunexmarkSkinInfo",
    "AsAq_Type_x":               "AnimationStateTracker",
    "Type_sXt":                  "TypeSxt",

    # Short PascalCase stragglers that still look obfuscated.
    "Rg":  "ObfRg",
    "Rj":  "ObfRj",
    "Wa":  "ObfWa",
    "Wg":  "ObfWg",
    "Wi":  "ObfWi",
    "Ww":  "ObfWw",
    "Xa":  "ObfXa",
    "Xb":  "ObfXb",
    "Xm":  "ObfXm",
    "Xo":  "ObfXo",
    "Xx":  "ObfXx",
    "W0":  "ObfW0",
    "W2":  "ObfW2",
    "W9":  "ObfW9",
    "Lk":  "ObfLk",

    # The retired "lunex" / LUNEX module: class name mismatch with ctor.
    "LUNEX":         "AppearanceSync",
    "Lunexmark":     "LunexmarkEffect",
}

CLASS_DECL_RE = re.compile(
    r"^\s*(?:public\s+|final\s+|abstract\s+|sealed\s+|non-sealed\s+|static\s+)*"
    r"(class|interface|enum|record)\s+([A-Za-z_$][\w$]*)",
    re.MULTILINE,
)


def apply_renames() -> list[tuple[str, str]]:
    applied: list[tuple[str, str]] = []
    # 1. Rename file + class declaration + self-references inside each file.
    for p in list(JAVA_ROOT.rglob("*.java")):
        old = p.stem
        if old not in SEMANTIC:
            continue
        new = SEMANTIC[old]
        new_path = p.with_name(new + ".java")
        if new_path.exists():
            continue
        text = p.read_text(encoding="utf-8")
        text = re.sub(
            rf"(\b(?:class|interface|enum|record)\s+){old}\b",
            rf"\1{new}",
            text,
            count=1,
        )
        text = re.sub(rf"\b{old}\b", new, text)
        new_path.write_text(text, encoding="utf-8")
        p.unlink()
        applied.append((old, new))

    # 2. Update refs across tree (word-boundary replace of old simple name).
    #    We must be careful: the OLD names are all PascalCase-ish and unlikely
    #    to collide with local variables (we already renamed varN -> argN).
    if applied:
        for java_file in JAVA_ROOT.rglob("*.java"):
            try:
                body = java_file.read_text(encoding="utf-8")
            except Exception:
                continue
            new_body = body
            for old, new in applied:
                new_body = re.sub(rf"\b{re.escape(old)}\b", new, new_body)
            if new_body != body:
                java_file.write_text(new_body, encoding="utf-8")
    return applied


def fix_ctor_case() -> int:
    """For any class whose primary ctor identifier differs only in case
    from the class name, rewrite the ctor identifier to match the class."""
    fixed = 0
    ctor_re_tmpl = r"(?m)^(\s*(?:public|protected|private)?\s*){ident}(\s*\()"
    for p in JAVA_ROOT.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        decl = CLASS_DECL_RE.search(text)
        if not decl:
            continue
        cls = decl.group(2)
        # Look for any name-shaped identifier used as a ctor matching cls.lower()
        # that isn't the class name itself.
        wrong_ctor = re.search(
            ctor_re_tmpl.format(ident=re.escape(cls.lower())), text
        )
        if wrong_ctor and cls != cls.lower():
            # Replace just that ctor occurrence.
            new_text = re.sub(
                ctor_re_tmpl.format(ident=re.escape(cls.lower())),
                rf"\1{cls}\2",
                text,
            )
            if new_text != text:
                p.write_text(new_text, encoding="utf-8")
                fixed += 1
                continue

        # Also handle the uppercase mismatch (e.g. ctor "LARP" in a "Lunex" class).
        # Skip; the above covers the live breakage pattern.
    return fixed


def hash_rename_remaining() -> list[tuple[str, str]]:
    """Any residual class still bearing obfuscation-shaped stem gets a
    stable `Obf_<8hex>` name based on its first-line hash so callers can
    find it and manual renames are easy later."""
    pat = re.compile(
        r"^(?:[A-Z][a-z]?As[A-Z][A-Za-z0-9_]*|As[A-Z][A-Za-z0-9_]*|.*_Type_.*|If\d*|For\d*)$"
    )
    applied: list[tuple[str, str]] = []
    for p in list(JAVA_ROOT.rglob("*.java")):
        stem = p.stem
        if stem in {"If", "For", "Switch", "DEFAULT"}:
            continue
        if not pat.fullmatch(stem):
            continue
        content = p.read_text(encoding="utf-8")
        tag = hashlib.sha1(content.encode("utf-8")).hexdigest()[:8]
        new = f"Obf_{tag}"
        new_path = p.with_name(new + ".java")
        if new_path.exists():
            continue
        content = re.sub(
            rf"(\b(?:class|interface|enum|record)\s+){stem}\b",
            rf"\1{new}",
            content,
            count=1,
        )
        content = re.sub(rf"\b{stem}\b", new, content)
        new_path.write_text(content, encoding="utf-8")
        p.unlink()
        applied.append((stem, new))

    if applied:
        for java_file in JAVA_ROOT.rglob("*.java"):
            try:
                body = java_file.read_text(encoding="utf-8")
            except Exception:
                continue
            new_body = body
            for old, new in applied:
                new_body = re.sub(rf"\b{re.escape(old)}\b", new, new_body)
            if new_body != body:
                java_file.write_text(new_body, encoding="utf-8")
    return applied


def main() -> int:
    if not JAVA_ROOT.exists():
        print(f"missing {JAVA_ROOT}", file=sys.stderr)
        return 2
    applied = apply_renames()
    for old, new in applied:
        print(f"  class {old}  ->  {new}")
    print(f"semantic renames: {len(applied)}")

    hashed = hash_rename_remaining()
    for old, new in hashed:
        print(f"  class {old}  ->  {new}  (hash fallback)")
    print(f"hash-fallback renames: {len(hashed)}")

    fixed = fix_ctor_case()
    print(f"ctor-case fixes: {fixed}")
    return 0


if __name__ == "__main__":
    sys.exit(main())

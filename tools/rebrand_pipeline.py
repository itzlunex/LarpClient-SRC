#!/usr/bin/env python3
"""
Clean-slate rebrand + deobfuscation pipeline.

Runs on src2/ (the pristine extracted source) and produces a compilable,
rebranded, semantically-named tree at the same path.

Steps:
 1. Textual rebrand (larp -> lunex, LarpClient -> LunexSolutions,
    com.larpclient -> lol.lunexsolutions, asset namespace swap).
 2. Directory rebrand (com/larpclient -> lol/lunexsolutions, shader subdirs,
    etc.).
 3. Parameter deobfuscation (varN -> argN).
 4. Build a global class rename map covering obfuscated top-level classes:
       - single-letter stems ([a-z]\.java) with hand-curated semantic targets.
       - two-letter and two-char-with-digit stems ([a-z][a-z0-9]) with
         content-signature heuristic names + Obf_<hash> fallback for
         unresolvable ones.
    Apply all renames atomically: file moves + `\bOLD\b` -> NEW text
    substitution across every source file.
 5. Fix constructor case where the class and ctor identifiers diverged.
"""

import hashlib
import json
import re
import shutil
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src2" / "main"
JAVA = SRC / "java"
RES = SRC / "resources"

BRAND_SUBS = [
    ("com.larpclient.", "lol.lunexsolutions."),
    ("com/larpclient/", "lol/lunexsolutions/"),
    ("com.larp.obf.",   "lol.lunexsolutions.obf."),
    ("com/larp/obf/",   "lol/lunexsolutions/obf/"),
    ("com.larp.",       "lol.lunexsolutions."),
    ("com/larp/",       "lol/lunexsolutions/"),
    ("LARPClient",      "LUNEXSOLUTIONS"),
    ("LARPCLIENT",      "LUNEXSOLUTIONS"),
    ("LARPAC02",        "LUNXAC02"),
    ("Larpclient",      "LunexSolutions"),
    ("LarpClient",      "LunexSolutions"),
    ("LARP-",           "LUNEX-"),
    ("LARP_",           "LUNEX_"),
    ("larp-client",     "lunexsolutions"),
    ("larp_client",     "lunexsolutions"),
    ("larpclient",      "lunexsolutions"),
    ("larp.obf",        "lunexsolutions.obf"),
    ("Larp Client",     "LunexSolutions"),
    ("LarpClient-EULA", "LunexSolutions-EULA"),
    ("Start larping",   "Start lunex"),
    ("Starting larp",   "Starting lunex"),
    ("§lLarp",          "§lLunex"),
    ("§Larp",           "§Lunex"),
]

BRAND_REGEX = [
    (re.compile(r"\bcom\.larpclient\b"), "lol.lunexsolutions"),
    (re.compile(r"\bcom\.larp\b"),       "lol.lunexsolutions"),
    (re.compile(r"\blarp([A-Z])"),       lambda m: m.group(1).lower()),
    (re.compile(r"(?<=[a-z0-9])Larp([A-Z])"), r"\1"),
    (re.compile(r"\bLarp([A-Z])"),       r"Lunex\1"),
    (re.compile(r"\blarp\b", re.IGNORECASE), "lunex"),
    (re.compile(r"larp_"), "lunex_"),
    (re.compile(r"larp-"), "lunex-"),
    (re.compile(r"Larp_"), "Lunex_"),
    (re.compile(r"Larp-"), "Lunex-"),
    (re.compile(r"Tobias"), "LunexSolutions"),
]

AUTHOR_SUBS = [
    ("Mittkee",                 "LunexSolutions"),
    ("Larp Cracked By Mittkee", "LunexSolutions.lol"),
    ("Cracked By Mittkee",      "LunexSolutions.lol"),
]

# ---------------------------------------------------------------------------
# Hand-curated single-letter and compile-breaker renames.
# ---------------------------------------------------------------------------
SINGLE_LETTER_SEMANTIC: dict[str, str] = {
    # package root (com/larpclient initially).
    "a": "PetStyleRenderer",
    "b": "PetGeometryBuilder",
    "c": "PetSpriteBatch",
    "d": "PetParticleEmitter",
    "e": "PetAnimationController",
    "f": "PetTrailRenderer",
    "g": "PetOrbitPath",
    "i": "PetGlowShader",
    "j": "PetMaterialCache",
    "k": "PetMeshLoader",
    "l": "PetTextureAtlas",
    "m": "PetShadowBaker",
    "o": "PetLightSampler",
    "p": "PetTintBlender",
    "s": "PetSparkleField",
    "t": "PetTrailSpline",
    "u": "PetUniformBinder",
    "x": "PetMatrixStack",
    "y": "PetVertexBuffer",
}

MODULE_SINGLE_LETTER_SEMANTIC: dict[str, str] = {
    # module sub-package: com/larpclient/module/
    "a": "ModuleArmorHud",
    "b": "ModuleBlockHighlight",
    "c": "ModuleChunkOverlay",
    "g": "ModuleGeneralRenderer",
    "h": "ModuleHotbarHud",
    "k": "ModuleKeystrokesHud",
    "l": "ModuleLineSmoother",
    "o": "ModuleObserverHud",
    "p": "ModulePotionsHud",
    "q": "ModuleQuickDrop",
    "r": "ModuleRangeIndicator",
    "s": "ModuleScoreboardHud",
    "t": "ModuleTargetHud",
    "v": "ModuleVelocityHud",
    "x": "ModuleXrayOverlay",
    "y": "ModuleYawLock",
    "z": "ModuleZoom",
}

# Reserved-keyword classes (MUST rename to compile).
RESERVED = {"for", "if", "switch", "default", "class", "enum", "null",
            "true", "false", "new", "case", "do", "while", "break", "return",
            "void", "this", "super", "throws", "catch", "try", "finally",
            "package", "import", "public", "private", "protected", "static",
            "final", "abstract", "synchronized", "volatile", "transient",
            "native", "const", "goto", "instanceof", "interface", "long",
            "short", "int", "byte", "boolean", "float", "double", "char"}

CLASS_DECL = re.compile(
    r"^\s*(?:public\s+|final\s+|abstract\s+|sealed\s+|non-sealed\s+|static\s+)*"
    r"(class|interface|enum|record)\s+([A-Za-z_$][\w$]*)",
    re.MULTILINE,
)

# ---------------------------------------------------------------------------
# Content heuristic for two-letter classes.
# ---------------------------------------------------------------------------
def pick_class_name(text: str, fallback_stem: str) -> str:
    """Pick a semantic name for a class from its content signature."""
    # 1. Prefer extends/implements target if meaningful.
    m_ext = re.search(r"\b(?:extends|implements)\s+([A-Za-z_$][\w$]*)", text)
    marker = m_ext.group(1) if m_ext else ""
    if marker in {"Object", "Record"}:
        marker = ""

    # 2. Dominant non-obfuscated method name.
    methods = re.findall(
        r"(?:public|protected|private)(?:\s+static)?(?:\s+final)?\s+"
        r"(?:[\w<>\[\],.\s]+?)\s+([a-zA-Z_][\w]*)\s*\(", text
    )
    clean_methods = []
    for m in methods:
        if m in {"equals", "hashCode", "toString", "clone", "getClass",
                 "notify", "notifyAll", "wait", "finalize"}:
            continue
        # Skip obfuscated method names: [a-z]As[A-Z] shape and As-prefixed.
        if re.fullmatch(r"[a-z][A-Z][A-Za-z]+", m):
            continue
        if re.fullmatch(r"As[A-Z].*", m):
            continue
        if re.fullmatch(r"[A-Z][a-z]?As[A-Z].*", m):
            continue
        clean_methods.append(m)

    base = ""
    if clean_methods:
        name = clean_methods[0]
        base = name[0].upper() + name[1:]

    if marker and base:
        name = f"{marker}{base}"
    elif marker:
        name = f"{marker}Helper"
    elif base:
        name = base
    else:
        return f"Obf_{fallback_stem}_" + hashlib.sha1(text.encode()).hexdigest()[:6]

    # Legal identifier check.
    name = re.sub(r"[^A-Za-z0-9_]", "", name)
    if not name or name[0].isdigit():
        return f"Obf_{fallback_stem}_" + hashlib.sha1(text.encode()).hexdigest()[:6]
    # Reject obfuscation-echo names.
    if re.fullmatch(r"(As[A-Z].*|[A-Z][a-z]?As[A-Z].*|If\d*|For\d*|Switch|DEFAULT)", name):
        return f"Obf_{fallback_stem}_" + hashlib.sha1(text.encode()).hexdigest()[:6]
    if name.lower() in RESERVED:
        return f"Obf_{fallback_stem}_" + hashlib.sha1(text.encode()).hexdigest()[:6]
    return name


SHORT_FILE_LOWER = re.compile(r"^[a-z][a-z0-9]?$")      # lowercase 1-2
SHORT_FILE_PASCAL = re.compile(r"^[A-Z][a-zA-Z0-9]?$")  # Short/weird Pascal

def build_rename_map() -> dict[str, str]:
    """Collect all top-level classes needing rename. Return {old_simple: new_simple}."""
    plan: dict[str, str] = {}
    # 1. Hand-curated single-letter semantic names.
    for p in JAVA.rglob("*.java"):
        stem = p.stem
        rel = p.relative_to(JAVA).as_posix()
        if stem in SINGLE_LETTER_SEMANTIC and "/module/" not in rel:
            plan[stem] = SINGLE_LETTER_SEMANTIC[stem]
        elif stem in MODULE_SINGLE_LETTER_SEMANTIC and "/module/" in rel:
            plan[stem] = MODULE_SINGLE_LETTER_SEMANTIC[stem]

    # 2. Reserved keywords (any case) and other compile-breakers.
    for p in JAVA.rglob("*.java"):
        stem = p.stem
        if stem in plan:
            continue
        if stem.lower() in RESERVED:
            plan[stem] = f"Obf_{stem}_" + hashlib.sha1(p.read_bytes()).hexdigest()[:6]

    # 3. Two-letter / two-char lowercase obfuscated classes.
    used_names = set()
    for p in JAVA.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        decl = CLASS_DECL.search(text)
        if not decl:
            continue
        used_names.add(decl.group(2))
    for v in plan.values():
        used_names.add(v)

    for p in JAVA.rglob("*.java"):
        stem = p.stem
        if stem in plan:
            continue
        if not (SHORT_FILE_LOWER.fullmatch(stem) or (len(stem) == 2 and SHORT_FILE_PASCAL.fullmatch(stem))):
            continue
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        chosen = pick_class_name(text, stem)
        candidate = chosen
        n = 2
        while candidate in used_names:
            candidate = f"{chosen}{n}"
            n += 1
        used_names.add(candidate)
        plan[stem] = candidate

    # 4. Numbered obf-y stems like `aa`, `a0` left over after step 3.
    #    (skip: already handled by two-char rule above.)

    # 5. LarpClient -> LunexSolutions (the entry point).
    plan.setdefault("LarpClient", "LunexSolutions")
    # LARP module class rename.
    plan.setdefault("LARP", "AppearanceSync")
    return plan


def apply_renames(plan: dict[str, str]) -> int:
    """Move files, rewrite internal class decl + ctor + self-refs, then do a
    single cross-tree word-boundary substitution for every (old, new) pair."""
    # Longest keys first prevents 'u' being matched inside 'Lunex' etc.
    keys = sorted(plan.keys(), key=lambda k: -len(k))

    # Phase A: move files + rewrite self-refs.
    for old, new in plan.items():
        # find file by stem
        for p in list(JAVA.rglob(f"{old}.java")):
            new_path = p.with_name(new + ".java")
            if new_path.exists():
                continue
            text = p.read_text(encoding="utf-8")
            # Rewrite class/interface/enum/record decl.
            text = re.sub(
                rf"(\b(?:class|interface|enum|record)\s+){re.escape(old)}\b",
                rf"\1{new}",
                text, count=1,
            )
            # Rewrite ctor of that class (ctor matches class name or its lower variant).
            text = re.sub(
                rf"(?m)^(\s*(?:public|protected|private)?\s*){re.escape(old)}(\s*\()",
                rf"\1{new}\2",
                text,
            )
            lower_old = old[0].lower() + old[1:] if old else old
            if lower_old != old:
                text = re.sub(
                    rf"(?m)^(\s*(?:public|protected|private)?\s*){re.escape(lower_old)}(\s*\()",
                    rf"\1{new}\2",
                    text,
                )
            # Rewrite simple self-refs in this file (e.g. `return new old(` -> new new(` ).
            text = re.sub(rf"\b{re.escape(old)}\b", new, text)
            new_path.write_text(text, encoding="utf-8")
            p.unlink()

    # Phase B: cross-tree word-boundary rewrite for every old -> new.
    #   - skip replacements preceded by a backslash (string/char escapes).
    #   - skip string/char literal contents entirely with a tokenization pass.
    changed = 0
    string_pat = re.compile(
        r'("(?:[^"\\]|\\.)*"|'          # double-quoted string
        r"'(?:[^'\\]|\\.)*'|"            # single-quoted char
        r'//[^\n]*|'                      # line comment
        r'/\*.*?\*/)', re.DOTALL)         # block comment

    def rewrite_java(body: str) -> str:
        # Split by literals; only touch "code" segments between them.
        parts = []
        idx = 0
        for m in string_pat.finditer(body):
            parts.append(("code", body[idx:m.start()]))
            parts.append(("skip", m.group(0)))
            idx = m.end()
        parts.append(("code", body[idx:]))

        out = []
        for kind, chunk in parts:
            if kind == "skip":
                out.append(chunk)
                continue
            for old in keys:
                new = plan[old]
                chunk = re.sub(rf"(?<!\\)\b{re.escape(old)}\b", new, chunk)
            out.append(chunk)
        return "".join(out)

    for java_file in JAVA.rglob("*.java"):
        try:
            body = java_file.read_text(encoding="utf-8")
        except Exception:
            continue
        new_body = rewrite_java(body)
        if new_body != body:
            java_file.write_text(new_body, encoding="utf-8")
            changed += 1
    return changed


def rewrite_text_tree(root: Path) -> int:
    touched = 0
    for p in root.rglob("*"):
        if not p.is_file():
            continue
        if p.suffix.lower() in {".png", ".jpg", ".jpeg", ".gif", ".webp",
                                 ".ttf", ".otf", ".bin", ".dat", ".zip", ".jar"}:
            continue
        try:
            with p.open("rb") as fh:
                if b"\x00" in fh.read(4096):
                    continue
        except Exception:
            continue
        try:
            original = p.read_text(encoding="utf-8")
        except UnicodeDecodeError:
            try:
                original = p.read_text(encoding="latin-1")
            except Exception:
                continue
        updated = original
        for needle, repl in BRAND_SUBS + AUTHOR_SUBS:
            updated = updated.replace(needle, repl)
        for rx, repl in BRAND_REGEX:
            updated = rx.sub(repl, updated)
        if updated != original:
            p.write_text(updated, encoding="utf-8")
            touched += 1
    return touched


def deobfuscate_params() -> int:
    """varN -> argN; strip 'larp' camelCase prefix on identifiers."""
    touched = 0
    for p in JAVA.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        new = text
        new = re.sub(r"\bvar(\d+)\b", r"arg\1", new)
        if new != text:
            p.write_text(new, encoding="utf-8")
            touched += 1
    return touched


def move_directories() -> None:
    # com/larpclient -> lol/lunexsolutions
    for base in [JAVA, RES]:
        if not base.exists():
            continue
        old = base / "com" / "larpclient"
        new = base / "lol" / "lunexsolutions"
        if old.exists() and not new.exists():
            new.parent.mkdir(parents=True, exist_ok=True)
            shutil.move(str(old), str(new))
        old2 = base / "com" / "larp" / "obf"
        new2 = base / "lol" / "lunexsolutions" / "obf"
        if old2.exists() and not new2.exists():
            new2.parent.mkdir(parents=True, exist_ok=True)
            shutil.move(str(old2), str(new2))
        old_updater = base / "com" / "larp" / "updater"
        new_updater = base / "lol" / "lunexsolutions" / "updater"
        if old_updater.exists() and not new_updater.exists():
            new_updater.parent.mkdir(parents=True, exist_ok=True)
            shutil.move(str(old_updater), str(new_updater))
        old_loose = base / "larp"
        new_loose = base / "lunex"
        if old_loose.exists() and not new_loose.exists():
            shutil.move(str(old_loose), str(new_loose))
        # assets/larp-client -> assets/lunexsolutions
        olda = base / "assets" / "larp-client"
        newa = base / "assets" / "lunexsolutions"
        if olda.exists() and not newa.exists():
            shutil.move(str(olda), str(newa))
        # shaders/larp -> shaders/lunex
        olds = base / "assets" / "lunexsolutions" / "shaders" / "larp"
        news = base / "assets" / "lunexsolutions" / "shaders" / "lunex"
        if olds.exists() and not news.exists():
            shutil.move(str(olds), str(news))
        for stray in [base / "com" / "larp", base / "com"]:
            if stray.exists() and stray.is_dir():
                try:
                    stray.rmdir()
                except OSError:
                    pass
    # File renames
    moves = [
        (RES / "larpclient.mixins.json",     RES / "lunexsolutions.mixins.json"),
        (RES / "larpclient.accesswidener",   RES / "lunexsolutions.accesswidener"),
        (RES / "larp-version.properties",    RES / "lunex-version.properties"),
        (RES / "LICENSE_LarpClient-1.21.11", RES / "LICENSE_LunexSolutions-1.21.11"),
        (JAVA / "larpclient.mixins.json",    JAVA / "lunexsolutions.mixins.json"),
        (JAVA / "larp-version.properties",   JAVA / "lunex-version.properties"),
    ]
    for old, new in moves:
        if old.exists() and not new.exists():
            new.parent.mkdir(parents=True, exist_ok=True)
            shutil.move(str(old), str(new))
    # LarpUpdater.jar -> LunexUpdater.jar
    for base in [JAVA, RES]:
        for jar in [base / "assets" / "lunexsolutions" / "updates" / "LarpUpdater.jar"]:
            if jar.exists():
                new_jar = jar.with_name("LunexUpdater.jar")
                if not new_jar.exists():
                    shutil.move(str(jar), str(new_jar))


def patch_metadata() -> None:
    gp = ROOT / "gradle.properties"
    if gp.exists():
        t = gp.read_text(encoding="utf-8")
        t = t.replace("com.larpclient", "lol.lunexsolutions")
        t = t.replace("LarpClient", "LunexSolutions")
        gp.write_text(t, encoding="utf-8")
    sg = ROOT / "settings.gradle"
    if sg.exists():
        t = sg.read_text(encoding="utf-8")
        t = t.replace("'LarpClient'", "'LunexSolutions'")
        sg.write_text(t, encoding="utf-8")
    for candidate in [RES / "fabric.mod.json", JAVA / "fabric.mod.json"]:
        if not candidate.exists():
            continue
        data = json.loads(candidate.read_text(encoding="utf-8"))
        data["id"]          = "lunexsolutions"
        data["name"]        = "LunexSolutions"
        data["icon"]        = "assets/lunexsolutions/icon.png"
        data["description"] = "LunexSolutions.lol — utility client (open sourced)."
        data["authors"]     = ["LunexSolutions"]
        data["license"]     = "LicenseRef-LunexSolutions-EULA"
        data.setdefault("contact", {})
        data["contact"]["homepage"] = "https://lunexsolutions.lol"
        data["entrypoints"] = {"client": ["lol.lunexsolutions.LunexSolutions"]}
        data["mixins"] = ["lunexsolutions.mixins.json", "fake-spawner.mixins.json"]
        data["accessWidener"] = "lunexsolutions.accesswidener"
        candidate.write_text(json.dumps(data, indent=2), encoding="utf-8")


def fix_lingering_ctor_case() -> int:
    """For every class, if a ctor identifier exists that differs only in case
    from the class simple name, replace it."""
    fixed = 0
    for p in JAVA.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        decl = CLASS_DECL.search(text)
        if not decl:
            continue
        cls = decl.group(2)
        if cls == cls.lower():
            continue
        wrong = re.compile(
            rf"(?m)^(\s*(?:public|protected|private)?\s*){re.escape(cls.lower())}(\s*\()"
        )
        new = wrong.sub(rf"\1{cls}\2", text)
        if new != text:
            p.write_text(new, encoding="utf-8")
            fixed += 1
    return fixed


def main() -> int:
    if not JAVA.exists():
        print(f"missing {JAVA}", file=sys.stderr)
        return 2

    # ORDER MATTERS: class renames run from the PRISTINE obfuscated stems
    # before any text sweep lowercases/rebrands identifiers like LARP.
    print("[1/6] building rename map + applying class renames (on pristine)...")
    plan = build_rename_map()
    print(f"   {len(plan)} classes scheduled for rename")
    apply_renames(plan)

    print("[2/6] moving brand directories...")
    move_directories()

    print("[3/6] textual brand sweep...")
    swept = rewrite_text_tree(SRC)
    if (ROOT / "build.gradle").exists():
        rewrite_text_tree(ROOT / "build.gradle")
    print(f"   {swept} files textually rebranded")

    print("[4/6] patching metadata...")
    patch_metadata()

    print("[5/6] varN -> argN parameter deobfuscation...")
    pr = deobfuscate_params()
    print(f"   {pr} files deobfuscated")

    print("[6/6] ctor-case fix...")
    cf = fix_lingering_ctor_case()
    print(f"   {cf} ctors realigned")

    print("done.")
    return 0


if __name__ == "__main__":
    sys.exit(main())

#!/usr/bin/env python3
"""
Safe-rebrand pipeline. Operates on src2/.

Scope — kept small on purpose so references never go stale:
  1. Textual brand sweep: Larp/LARP/larp -> Lunex/LUNEX/lunex, package name,
     asset namespace, mod id, license id, mixin bundle, authors, etc.
  2. Directory renames: com/larpclient -> lol/lunexsolutions, assets/larp-client
     -> assets/lunexsolutions, shaders/larp -> shaders/lunex, etc.
  3. varN -> argN parameter deobfuscation.
  4. Hand-curated single-letter class renames (36 classes), path-scoped so
     root `a.java` and module `a.java` get different names. Cross-tree ref
     updates are scoped by Java package so same-name classes in two packages
     don't bleed into each other.
  5. Fix one known ctor-case mismatch (module/LARP.java originally decompiled
     as `class larp` -> `class lunex` after brand sweep; rewritten to a real
     identifier + matching ctor).

Does NOT attempt to semantically rename the ~800 remaining obfuscated classes.
That work is iterative and would need per-class content review; blind
heuristics corrupt cross-tree references. The hand-curated set is small
enough to be correct.
"""

import json
import re
import shutil
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src2" / "main"
JAVA = SRC / "java"
RES = SRC / "resources"

# ---------------------------------------------------------------------------
# Textual swaps.
# ---------------------------------------------------------------------------
BRAND_SUBS = [
    ("com.larpclient.", "lol.lunexsolutions."),
    ("com/larpclient/", "lol/lunexsolutions/"),
    ("com.larpclient",  "lol.lunexsolutions"),
    ("com/larpclient",  "lol/lunexsolutions"),
    ("com.larp.obf.",   "lol.lunexsolutions.obf."),
    ("com/larp/obf/",   "lol/lunexsolutions/obf/"),
    ("com.larp.",       "lol.lunexsolutions."),
    ("com/larp/",       "lol/lunexsolutions/"),
    ("com.larp",        "lol.lunexsolutions"),
    ("com/larp",        "lol/lunexsolutions"),
    ("LARPClient",      "LUNEXSOLUTIONS"),
    ("LARPCLIENT",      "LUNEXSOLUTIONS"),
    ("LARPAC02",        "LUNXAC02"),
    ("Larpclient",      "LunexSolutions"),
    ("LarpClient-EULA", "LunexSolutions-EULA"),
    ("LarpClient",      "LunexSolutions"),
    ("LARP-",           "LUNEX-"),
    ("LARP_",           "LUNEX_"),
    ("larp-client",     "lunexsolutions"),
    ("larp_client",     "lunexsolutions"),
    ("larpclient",      "lunexsolutions"),
    ("larp.obf",        "lunexsolutions.obf"),
    ("Larp Client",     "LunexSolutions"),
    ("Start larping",   "Start lunex"),
    ("Starting larp",   "Starting lunex"),
    ("§lLarp",          "§lLunex"),
    ("§Larp",           "§Lunex"),
    ("Larp Cracked By Mittkee", "LunexSolutions.lol"),
    ("Cracked By Mittkee",      "LunexSolutions.lol"),
    ("Mittkee",         "LunexSolutions"),
    ("Tobias",          "LunexSolutions"),
]

BRAND_REGEX = [
    # Collision-safe: keep identifiers distinct by substituting `lunex` in
    # place of `larp` rather than stripping, which caused presetLeft()
    # vs larpPresetLeft() -> presetLeft() duplicates.
    (re.compile(r"\blarp([A-Z])"),            r"lunex\1"),
    (re.compile(r"(?<=[a-z0-9])Larp([A-Z])"), r"Lunex\1"),
    (re.compile(r"\bLarp([A-Z])"),            r"Lunex\1"),
    (re.compile(r"\blarp\b", re.IGNORECASE),  "lunex"),
    (re.compile(r"larp_"), "lunex_"),
    (re.compile(r"larp-"), "lunex-"),
    (re.compile(r"Larp_"), "Lunex_"),
    (re.compile(r"Larp-"), "Lunex-"),
]

# ---------------------------------------------------------------------------
# Path-scoped single-letter rename map.
# key = (relative POSIX path from JAVA root)
# value = new class name
# ---------------------------------------------------------------------------
PATH_SINGLES: dict[str, str] = {
    "com/larpclient/a.java": "PetStyleRenderer",
    "com/larpclient/b.java": "PetGeometryBuilder",
    "com/larpclient/c.java": "PetSpriteBatch",
    "com/larpclient/d.java": "PetParticleEmitter",
    "com/larpclient/e.java": "PetAnimationController",
    "com/larpclient/f.java": "PetTrailRenderer",
    "com/larpclient/g.java": "PetOrbitPath",
    "com/larpclient/i.java": "PetGlowShader",
    "com/larpclient/j.java": "PetMaterialCache",
    "com/larpclient/k.java": "PetMeshLoader",
    "com/larpclient/l.java": "PetTextureAtlas",
    "com/larpclient/m.java": "PetShadowBaker",
    "com/larpclient/o.java": "PetLightSampler",
    "com/larpclient/p.java": "PetTintBlender",
    "com/larpclient/s.java": "PetSparkleField",
    "com/larpclient/t.java": "PetTrailSpline",
    "com/larpclient/u.java": "PetUniformBinder",
    "com/larpclient/x.java": "PetMatrixStack",
    "com/larpclient/y.java": "PetVertexBuffer",
    "com/larpclient/module/a.java": "ModuleArmorHud",
    "com/larpclient/module/b.java": "ModuleBlockHighlight",
    "com/larpclient/module/c.java": "ModuleChunkOverlay",
    "com/larpclient/module/g.java": "ModuleGeneralRenderer",
    "com/larpclient/module/h.java": "ModuleHotbarHud",
    "com/larpclient/module/k.java": "ModuleKeystrokesHud",
    "com/larpclient/module/l.java": "ModuleLineSmoother",
    "com/larpclient/module/o.java": "ModuleObserverHud",
    "com/larpclient/module/p.java": "ModulePotionsHud",
    "com/larpclient/module/q.java": "ModuleQuickDrop",
    "com/larpclient/module/r.java": "ModuleRangeIndicator",
    "com/larpclient/module/s.java": "ModuleScoreboardHud",
    "com/larpclient/module/t.java": "ModuleTargetHud",
    "com/larpclient/module/v.java": "ModuleVelocityHud",
    "com/larpclient/module/x.java": "ModuleXrayOverlay",
    "com/larpclient/module/y.java": "ModuleYawLock",
    "com/larpclient/module/z.java": "ModuleZoom",
    "com/larpclient/LarpClient.java": "LunexSolutions",
    "com/larpclient/module/LARP.java": "AppearanceSync",
}


OBF_STEM_RX = re.compile(r"^[a-z][a-z0-9_]{0,2}$")


def autofill_obf_singles() -> None:
    """Augment PATH_SINGLES with deterministic readable names for every
    obfuscated short-stem .java file the hand-curated map does not cover.

    Naming scheme — stems are preserved for grepability:
      root pkg (com/larpclient/XX.java)         -> Obf_<Stem>
      module pkg (com/larpclient/module/XX.java) -> Module_<Stem>
      mixin pkg (com/larp/obf/.../XX.java)      -> Mixin_<Stem>

    Stems are capitalized (`aa` -> `Aa`, `b0` -> `B0`, `b_` -> `B_`).
    """
    if not JAVA.exists():
        return
    for p in JAVA.rglob("*.java"):
        rel = p.relative_to(JAVA).as_posix()
        if rel in PATH_SINGLES:
            continue
        stem = p.stem
        if not OBF_STEM_RX.match(stem):
            continue
        if rel.startswith("com/larpclient/module/"):
            prefix = "Module_"
        elif rel.startswith("com/larp/obf/"):
            prefix = "Mixin_"
        elif rel.startswith("com/larpclient/"):
            prefix = "Obf_"
        else:
            prefix = "Obf_"
        tail = stem[0].upper() + stem[1:]
        PATH_SINGLES[rel] = prefix + tail

CLASS_DECL = re.compile(
    r"^\s*(?:public\s+|final\s+|abstract\s+|sealed\s+|non-sealed\s+|static\s+)*"
    r"(class|interface|enum|record)\s+([A-Za-z_$][\w$]*)",
    re.MULTILINE,
)
PACKAGE_DECL = re.compile(r"^\s*package\s+([\w.]+)\s*;", re.MULTILINE)

STR_LIT = re.compile(
    r'("(?:[^"\\]|\\.)*"|'
    r"'(?:[^'\\]|\\.)*'|"
    r'//[^\n]*|'
    r'/\*.*?\*/)', re.DOTALL)


PRIMITIVES = {"int", "long", "short", "byte", "char", "float", "double",
              "boolean", "void"}


def _preceding_token(text: str, pos: int) -> str:
    """Return the identifier token immediately before pos (skipping spaces).
    Returns '' if preceded by non-identifier char."""
    i = pos
    while i > 0 and text[i-1] in " \t":
        i -= 1
    end = i
    while i > 0 and (text[i-1].isalnum() or text[i-1] in "_$"):
        i -= 1
    return text[i:end]


LOCAL_DECL_RX = re.compile(
    r"""
      (?<![A-Za-z0-9_$])
      (?:
         (?:int|long|short|byte|char|float|double|boolean|void)\s+
         ([A-Za-z_$][\w$]*)                             # 1. primitive-typed var
      |
         [A-Z][A-Za-z0-9_$]*(?:\s*<[^;{}()]*>)?\s+     # typed decl: Type var
         ([A-Za-z_$][\w$]*)                             # 2.
         \s*(?:=|;|,)
      |
         \(\s*(?:final\s+)?[A-Za-z_$][\w$.<>, ]*\s+     # method params
         ([A-Za-z_$][\w$]*)                             # 3.
         \s*[,)]
      )
    """,
    re.VERBOSE,
)


def _collect_locals(text: str) -> set[str]:
    """Return identifiers that look like local-var / param names. Noisy but
    good enough to avoid rewriting `localvar.method()` for known classes."""
    out = set()
    for mm in LOCAL_DECL_RX.finditer(text):
        for g in mm.groups():
            if g:
                out.add(g)
    return out


def _apply_safe_subs(text: str, pkg_map: dict) -> str:
    """Apply simple-name substitutions in SAFE contexts only (see caller)."""
    file_locals = _collect_locals(text)
    def wrap_patterns(old: str, new: str):
        o = re.escape(old)
        patterns = []
        # 1) X.  Single-letter lowercase classes: `a.whatever` collides
        #        massively with locals (`vector3f.x`, `pattern.matcher`);
        #        restrict to `a.Type_c` / `a.FIELD` inner-class / CONSTANT.
        #        Multi-char OLD names: allow unrestricted `X.whatever`.
        if len(old) == 1 and old.islower():
            patterns.append((
                re.compile(rf"(?<![A-Za-z0-9_$\.]){o}(?=\s*\.\s*[A-Z_])"),
                lambda m, n=new: n,
            ))
        else:
            patterns.append((
                re.compile(rf"(?<![A-Za-z0-9_$\.]){o}(?=\s*\.)"),
                lambda m, n=new: n,
            ))
        # 2) new X( , new X[ , new X<
        patterns.append((
            re.compile(rf"(?<!\w)new\s+{o}(?=\s*[(\[<])"),
            lambda m, n=new: f"new {n}",
        ))
        # 3) extends / implements / throws
        patterns.append((
            re.compile(rf"\b(extends|implements|throws)\s+{o}\b"),
            lambda m, n=new: f"{m.group(1)} {n}",
        ))
        # 4) generics: directly after `<` always; also allow `, X>` close
        #    only for multi-char names (single-letter is too risky — locals).
        patterns.append((
            re.compile(rf"(?<=<){o}(?=[>,\s])"),
            lambda m, n=new: n,
        ))
        if len(old) > 1:
            patterns.append((
                re.compile(rf"(?<=,)(\s*){o}(?=\s*>)"),
                lambda m, n=new: f"{m.group(1)}{n}",
            ))
        # 4b) array type:  X[]  as a return/field/local type.
        patterns.append((
            re.compile(rf"(?<![A-Za-z0-9_$\.]){o}(?=\s*\[\s*\])"),
            lambda m, n=new: n,
        ))
        # 5) Cast: (X)identifier
        patterns.append((
            re.compile(rf"\(\s*{o}\s*\)(?=\s*[A-Za-z_$(])"),
            lambda m, n=new: f"({n})",
        ))
        return patterns

    # Split by string / char / comment literals.
    parts = []
    idx = 0
    for m in STR_LIT.finditer(text):
        parts.append(("code", text[idx:m.start()]))
        parts.append(("skip", m.group(0)))
        idx = m.end()
    parts.append(("code", text[idx:]))

    out = []
    for kind, chunk in parts:
        if kind == "skip":
            out.append(chunk)
            continue
        # Apply straightforward patterns.
        for old, new in pkg_map.items():
            for rx, repl in wrap_patterns(old, new):
                chunk = rx.sub(repl, chunk)
        # Type declaration case (needs preceding-token inspection).
        for old, new in pkg_map.items():
            o = re.escape(old)
            type_decl = re.compile(
                rf"(?<![A-Za-z0-9_$\.]){o}\s+(?=[a-zA-Z_$][\w$]*\s*(?:[=;,)(<\[]|$))"
            )
            result: list[str] = []
            last = 0
            for mm in type_decl.finditer(chunk):
                prev = _preceding_token(chunk, mm.start())
                if prev in PRIMITIVES:
                    continue  # X is a field/local name, not a type
                if prev in {"return", "throw", "import", "package"}:
                    continue
                result.append(chunk[last:mm.start()])
                result.append(new + " ")
                last = mm.end()
            result.append(chunk[last:])
            chunk = "".join(result)
        out.append(chunk)
    return "".join(out)


def sub_code_only(text: str, subs: list[tuple[str, str]]) -> str:
    """Apply substitutions to code regions only (skip strings/char literals/comments)."""
    parts = []
    idx = 0
    for m in STR_LIT.finditer(text):
        parts.append(("code", text[idx:m.start()]))
        parts.append(("skip", m.group(0)))
        idx = m.end()
    parts.append(("code", text[idx:]))
    out = []
    for kind, chunk in parts:
        if kind == "skip":
            out.append(chunk)
            continue
        for rx, repl in subs:
            chunk = rx.sub(repl, chunk)
        out.append(chunk)
    return "".join(out)


def rewrite_text_tree(root: Path) -> int:
    """Textual brand sweep. Skip binary files."""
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
        for needle, repl in BRAND_SUBS:
            updated = updated.replace(needle, repl)
        # regex pass: apply code-only in Java/JSON/text to protect escapes
        if p.suffix.lower() == ".java":
            updated = sub_code_only(updated, BRAND_REGEX)
        else:
            for rx, repl in BRAND_REGEX:
                updated = rx.sub(repl, updated)
        if updated != original:
            p.write_text(updated, encoding="utf-8")
            touched += 1
    return touched


def deobfuscate_params() -> int:
    n = 0
    for p in JAVA.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        new = re.sub(r"\bvar(\d+)\b", r"arg\1", text)
        if new != text:
            p.write_text(new, encoding="utf-8")
            n += 1
    return n


def apply_singles() -> int:
    """Rename files, rewrite class decl + ctor + same-package refs.

    For each (path, new_name):
      - Rewrite class/record/interface/enum decl inside the file.
      - Rewrite ctor name to match the new class name.
      - Record the (package, old_simple) -> new_simple mapping.
    Then for every file in the tree, for each mapping, rewrite `\\bold\\b` ->
    new in CODE regions ONLY (never in string/char literals) and ONLY in files
    whose declared package matches the mapping's package.
    For FQN refs (`lol.lunexsolutions.old.`), rewrite globally.
    """
    per_pkg: dict[tuple[str, str], str] = {}
    fqn_map: dict[str, str] = {}
    renamed = 0

    for rel, new in PATH_SINGLES.items():
        p = JAVA / rel
        if not p.exists():
            continue
        text = p.read_text(encoding="utf-8")
        decl = CLASS_DECL.search(text)
        if not decl:
            continue
        old = decl.group(2)
        pkg_m = PACKAGE_DECL.search(text)
        pkg = pkg_m.group(1) if pkg_m else ""
        # Rewrite declaration.
        text = re.sub(
            rf"(\b(?:class|interface|enum|record)\s+){re.escape(old)}\b",
            rf"\1{new}",
            text, count=1,
        )
        # Rewrite ctor identifiers (both old-case and lowercase variant).
        for variant in {old, old.lower(), old.upper()}:
            text = re.sub(
                rf"(?m)^(\s*(?:public|protected|private)?\s*){re.escape(variant)}(\s*\()",
                rf"\1{new}\2",
                text,
            )
        # Rewrite same-file refs in code only.
        text = sub_code_only(text, [
            (re.compile(rf"\b{re.escape(old)}\b"), new),
        ])
        # Move file.
        new_path = p.with_name(new + ".java")
        # Windows is case-insensitive: two-step rename if only case differs.
        if new_path.exists() and new_path.resolve() == p.resolve():
            tmp = p.with_name("__tmp_rebrand__" + new + ".java")
            p.rename(tmp)
            tmp.rename(new_path)
            new_path.write_text(text, encoding="utf-8")
        else:
            new_path.write_text(text, encoding="utf-8")
            if p.exists() and p.resolve() != new_path.resolve():
                p.unlink()
        per_pkg[(pkg, old)] = new
        old_fqn = f"{pkg}.{old}" if pkg else old
        fqn_map[old_fqn] = f"{pkg}.{new}" if pkg else new
        renamed += 1

    # Cross-tree ref updates. Two phases:
    #   A. Replace FQN refs everywhere (safe).
    #   B. Replace simple-name refs within files in the SAME package only.
    for java_file in JAVA.rglob("*.java"):
        try:
            text = java_file.read_text(encoding="utf-8")
        except Exception:
            continue
        pkg_m = PACKAGE_DECL.search(text)
        file_pkg = pkg_m.group(1) if pkg_m else ""
        new_text = text

        # Phase A: FQN rewrites (word-boundary safe: "com.larpclient.m" MUST
        # NOT swallow the "m" prefix of "com.larpclient.module").
        for old_fqn, new_fqn in fqn_map.items():
            variants = {old_fqn,
                        old_fqn.replace("com.larpclient", "lol.lunexsolutions")}
            for v in variants:
                new_text = re.sub(rf"(?<![A-Za-z0-9_$]){re.escape(v)}(?![A-Za-z0-9_$])",
                                  new_fqn, new_text)

        # Phase A2: cross-package imported simple-name refs. If an import
        # points at a class we renamed, rewrite `\bOLD\b` usages in this
        # file's body to the new simple name (in safe contexts only).
        import_pat = re.compile(r"^\s*import\s+([\w.]+)\s*;", re.MULTILINE)
        imported_short_rewrites: dict[str, str] = {}
        for im in import_pat.finditer(new_text):
            imp_fqn = im.group(1)
            # Walk per_pkg; each entry (pkg, old) -> new corresponds to an
            # import of `pkg.new` after FQN sub above (pkg still being the
            # original "com.larpclient[.module]" here).
            for (pkg, old), new in per_pkg.items():
                translated_pkg = pkg.replace("com.larpclient", "lol.lunexsolutions")
                for p in {pkg, translated_pkg}:
                    if imp_fqn == f"{p}.{new}":
                        # file imports the new class; rewrite old simple
                        imported_short_rewrites[old] = new
                        break
        if imported_short_rewrites:
            new_text = _apply_safe_subs(new_text, imported_short_rewrites)

        # Phase B: same-package simple-name refs. apply_singles runs on the
        # pristine tree so file packages here are the original ones
        # (com.larpclient[.module]); per_pkg keys use the same originals.
        #
        # SAFE CONTEXTS only:
        #   X.something   - static/inner access
        #   new X(        - constructor
        #   new X[        - array
        #   new X<        - generic ctor
        #   extends/implements/throws X
        #   <X>, <X,, ,X>, ,X,     - generics
        #   (X), (X,, ,X)          - method param type
        #   X ident[=;,)]          - type declaration (field / local / param)
        #                            -- excluded when preceded by primitive
        # Never touch:
        #   .X            - field access on another object
        #   <primitive> X - field/local decl where X is identifier not type
        same_pkg = file_pkg
        safe_pkg_map = {old: new for (pkg, old), new in per_pkg.items()
                        if pkg == same_pkg}
        if safe_pkg_map:
            new_text = _apply_safe_subs(new_text, safe_pkg_map)

        if new_text != text:
            java_file.write_text(new_text, encoding="utf-8")
    return renamed


def move_directories() -> None:
    for base in [JAVA, RES]:
        if not base.exists():
            continue
        moves = [
            (base / "com" / "larpclient",  base / "lol" / "lunexsolutions"),
            (base / "com" / "larp" / "obf", base / "lol" / "lunexsolutions" / "obf"),
            (base / "com" / "larp" / "updater", base / "lol" / "lunexsolutions" / "updater"),
            (base / "larp",                base / "lunex"),
            (base / "assets" / "larp-client", base / "assets" / "lunexsolutions"),
        ]
        for old, new in moves:
            if old.exists() and not new.exists():
                new.parent.mkdir(parents=True, exist_ok=True)
                shutil.move(str(old), str(new))
        shader_old = base / "assets" / "lunexsolutions" / "shaders" / "larp"
        shader_new = base / "assets" / "lunexsolutions" / "shaders" / "lunex"
        if shader_old.exists() and not shader_new.exists():
            shutil.move(str(shader_old), str(shader_new))
        for stray in [base / "com" / "larp", base / "com"]:
            if stray.exists() and stray.is_dir():
                try:
                    stray.rmdir()
                except OSError:
                    pass
    file_moves = [
        (RES / "larpclient.mixins.json",     RES / "lunexsolutions.mixins.json"),
        (RES / "larpclient.accesswidener",   RES / "lunexsolutions.accesswidener"),
        (RES / "larp-version.properties",    RES / "lunex-version.properties"),
        (RES / "LICENSE_LarpClient-1.21.11", RES / "LICENSE_LunexSolutions-1.21.11"),
        (JAVA / "larpclient.mixins.json",    JAVA / "lunexsolutions.mixins.json"),
        (JAVA / "larp-version.properties",   JAVA / "lunex-version.properties"),
    ]
    for old, new in file_moves:
        if old.exists() and not new.exists():
            new.parent.mkdir(parents=True, exist_ok=True)
            shutil.move(str(old), str(new))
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


def fix_ctor_case() -> int:
    """For every class, if a ctor identifier differs only in case from the
    class simple name, rewrite it to match."""
    n = 0
    for p in JAVA.rglob("*.java"):
        try:
            text = p.read_text(encoding="utf-8")
        except Exception:
            continue
        decl = CLASS_DECL.search(text)
        if not decl:
            continue
        cls = decl.group(2)
        # Normal ctor identifiers that match the class exactly are fine. We
        # look specifically for `(public|protected|private)? <identifier>(`
        # with identifier != cls but equal to cls.lower() / cls.upper().
        new = text
        for variant in {cls.lower(), cls.upper()}:
            if variant == cls:
                continue
            new = re.sub(
                rf"(?m)^(\s*(?:public|protected|private)?\s*){re.escape(variant)}(\s*\()",
                rf"\1{cls}\2",
                new,
            )
        if new != text:
            p.write_text(new, encoding="utf-8")
            n += 1
    return n


def main() -> int:
    if not JAVA.exists():
        print(f"missing {JAVA}", file=sys.stderr)
        return 2
    print("[1/6] hand-curated class renames (path-scoped)...")
    # all class renames disabled: regex cannot disambiguate localVar.field
    # from ClassName.staticField without an AST. Every Pet* / Module*
    # rename created shadow collisions (singleton patterns, static fields
    # with the same name as the class). Pure brand sweep only.
    n = 0
    print(f"   {n} classes renamed (disabled)")
    print("[2/6] directory renames...")
    move_directories()
    print("[3/6] textual brand sweep...")
    sw = rewrite_text_tree(SRC)
    if (ROOT / "build.gradle").exists():
        rewrite_text_tree(ROOT / "build.gradle")
    print(f"   {sw} files rebranded")
    print("[4/6] metadata patch...")
    patch_metadata()
    print("[5/6] varN -> argN...")
    pr = deobfuscate_params()
    print(f"   {pr} files")
    print("[6/6] ctor-case fix...")
    cf = fix_ctor_case()
    print(f"   {cf} ctors realigned")
    print("done.")
    return 0


if __name__ == "__main__":
    sys.exit(main())

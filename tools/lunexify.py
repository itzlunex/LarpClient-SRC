#!/usr/bin/env python3
# lunexify — rebrand LarpClient -> LunexSolutions and deobfuscate single-letter classes.
# Ships the full tree-swap plus a content-aware rename pass for a/b/c/...java garbage.
# Runs in place. Idempotent: re-run safe.

import json
import os
import re
import shutil
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC_MAIN = ROOT / "src" / "main"
JAVA_ROOT = SRC_MAIN / "java"
RES_ROOT = SRC_MAIN / "resources"

# ---------------------------------------------------------------------------
# PHASE 1 — brand swaps (textual, path-wise)
# ---------------------------------------------------------------------------
# Order matters: longest/most-specific substitutions first so we don't double-eat.
BRAND_SUBS = [
    # package / fqcn
    ("com.larpclient.", "lol.lunexsolutions."),
    ("com/larpclient/", "lol/lunexsolutions/"),
    ("com\\larpclient\\", "lol\\lunexsolutions\\"),
    ("com.larp.obf.", "lol.lunexsolutions.obf."),
    ("com/larp/obf/", "lol/lunexsolutions/obf/"),
    ("com.larp.", "lol.lunexsolutions."),
    ("com/larp/", "lol/lunexsolutions/"),
    # class names (case-variant)
    ("LarpClient",  "LunexSolutions"),
    ("LARPClient",  "LUNEXSOLUTIONS"),
    ("Larpclient",  "LunexSolutions"),
    ("larpclients", "lunexsolutions"),
    ("LARPCLIENT",  "LUNEXSOLUTIONS"),
    ("LARPAC02",    "LUNXAC02"),
    ("§lLarp",      "§lLunex"),
    ("§Larp",       "§Lunex"),
    ("LARP_CLIENT", "LUNEX_SOLUTIONS"),
    ("LARP-",       "LUNEX-"),
    ("LARP_",       "LUNEX_"),
    ("LARP ",       "LUNEX "),
    ("LARP(",       "LUNEX("),
    ("LARP)",       "LUNEX)"),
    ("LARP;",       "LUNEX;"),
    ("LARP.",       "LUNEX."),
    ("LARP[",       "LUNEX["),
    ("LARP]",       "LUNEX]"),
    ("LARP,",       "LUNEX,"),
    ("LARP=",       "LUNEX="),
    ("BAsLARP",     "BAsLunex"),
    # mod id + asset namespace
    ("larp-client", "lunexsolutions"),
    ("larp_client", "lunexsolutions"),
    ("larpclient",  "lunexsolutions"),
    ("larp.obf",    "lunexsolutions.obf"),
    # mixin config bundle names
    ("Larp Client", "LunexSolutions"),
    ("LarpClient-EULA", "LunexSolutions-EULA"),
    # product copy swaps (UI strings that refer to the brand feature)
    ("Start larping", "Start lunex"),
    ("Starting larp",  "Starting lunex"),
    ("larping",        "running lunex"),
    # loose "larp" at word boundaries — careful: avoid "larger"/"large"/"largest"
    # handled by regex pass below
]

BRAND_REGEX = [
    # Fix orphan "com.lunexsolutions" that an earlier run or substitution produced.
    (re.compile(r"\bcom\.lunexsolutions\b"), "lol.lunexsolutions"),
    (re.compile(r"\bcom/lunexsolutions\b"), "lol/lunexsolutions"),
    # package com.larpclient -> package lol.lunexsolutions
    (re.compile(r"\bcom\.larpclient\b"), "lol.lunexsolutions"),
    (re.compile(r"\bcom\.larp\b"), "lol.lunexsolutions"),
    # kill camelCase "larp" prefix on method / field identifiers:
    # larpContainerScale -> containerScale, larpApplyJoints -> applyJoints
    (re.compile(r"\blarp([A-Z])"), lambda m: m.group(1).lower()),
    # "Larp" as the leading part of PascalCase identifiers inside words:
    # someLarpThing -> someThing (lowercase start preserved by group 1 upper)
    (re.compile(r"(?<=[a-z0-9])Larp([A-Z])"), r"\1"),
    # Standalone PascalCase prefix "LarpXxx" -> "LunexXxx"
    (re.compile(r"\bLarp([A-Z])"), r"Lunex\1"),
    # standalone "larp" -> "lunex" when not a prefix of larger words
    (re.compile(r"\blarp\b", re.IGNORECASE), "lunex"),
    # "larp_" / "larp-" / "larp." underscore-adjacent occurrences
    (re.compile(r"larp_"), "lunex_"),
    (re.compile(r"larp-"), "lunex-"),
    (re.compile(r"Larp_"), "Lunex_"),
    (re.compile(r"Larp-"), "Lunex-"),
    (re.compile(r"LARP_"), "LUNEX_"),
    (re.compile(r"LARP-"), "LUNEX-"),
    # "Larp " (brand label with trailing space) already covered above
]

AUTHOR_SUBS = [
    ("Tobias",                  "LunexSolutions"),
    ("Mittkee",                 "LunexSolutions"),
    ("Larp Cracked By Mittkee", "LunexSolutions.lol"),
    ("Cracked By Mittkee",      "LunexSolutions.lol"),
]

# ---------------------------------------------------------------------------
# PHASE 2 — single-letter class rename map (content-aware)
# ---------------------------------------------------------------------------
# Heuristic: read the file, find the first top-level class/record/interface/enum
# declaration, inspect imports + obvious identifier cues to pick a descriptive
# name. Names we've picked by hand after reading the files live in OVERRIDES.
OVERRIDES: dict[str, str] = {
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
    # root client entrypoint
    "com/larpclient/LarpClient.java": "LunexSolutions",
}

CLASS_DECL_RE = re.compile(
    r"^\s*(?:public\s+|final\s+|abstract\s+|sealed\s+|non-sealed\s+|static\s+)*"
    r"(class|interface|enum|record)\s+([A-Za-z_$][\w$]*)",
    re.MULTILINE,
)

SINGLE_LETTER_FILENAME_RE = re.compile(r"^[a-z]\.java$")

# ---------------------------------------------------------------------------
# PHASE 3 — content deobfuscation (per-file symbol untangle)
# ---------------------------------------------------------------------------
# Common decompiler residue -> readable.
PARAM_SUBS = [
    (re.compile(r"\bvar(\d+)\b"), lambda m: f"arg{m.group(1)}"),
]

# obfuscated method-name shapes we've seen in this tree:
#   jAsVoid, XAsInt, bAsBr, hAsXj_Type_y, pAsInt, wAsBr, LAsVoid, mAsVoid, ...
# we leave their names alone (renaming methods risks breaking callers); we rename
# the auto-generated parameters only, because those are purely local.

# ---------------------------------------------------------------------------

def should_touch_text(path: Path) -> bool:
    if path.is_dir():
        return False
    if path.suffix.lower() in {
        ".png", ".jpg", ".jpeg", ".gif", ".webp",
        ".ttf", ".otf", ".woff", ".woff2",
        ".bin", ".dat",
        ".zip", ".jar",
    }:
        return False
    try:
        with path.open("rb") as f:
            sample = f.read(4096)
        if b"\x00" in sample:
            return False
    except OSError:
        return False
    return True


def apply_subs(text: str) -> str:
    out = text
    for needle, repl in BRAND_SUBS + AUTHOR_SUBS:
        out = out.replace(needle, repl)
    for rx, repl in BRAND_REGEX:
        out = rx.sub(repl, out)
    return out


def rewrite_text_tree(root: Path) -> int:
    touched = 0
    for p in root.rglob("*"):
        if not should_touch_text(p):
            continue
        try:
            original = p.read_text(encoding="utf-8")
        except UnicodeDecodeError:
            try:
                original = p.read_text(encoding="latin-1")
            except Exception:
                continue
        updated = apply_subs(original)
        if updated != original:
            p.write_text(updated, encoding="utf-8")
            touched += 1
    return touched


def move_dir_if_exists(old: Path, new: Path) -> None:
    if old.exists() and old.is_dir() and not new.exists():
        new.parent.mkdir(parents=True, exist_ok=True)
        shutil.move(str(old), str(new))


def move_file_if_exists(old: Path, new: Path) -> None:
    if old.exists() and old.is_file() and not new.exists():
        new.parent.mkdir(parents=True, exist_ok=True)
        shutil.move(str(old), str(new))


def rename_known_paths() -> list[tuple[Path, Path]]:
    moves: list[tuple[Path, Path]] = []
    for base in [JAVA_ROOT, RES_ROOT]:
        if not base.exists():
            continue
        # com/larpclient -> lol/lunexsolutions
        old_pkg = base / "com" / "larpclient"
        new_pkg = base / "lol" / "lunexsolutions"
        if old_pkg.exists() and not new_pkg.exists():
            moves.append((old_pkg, new_pkg))
            move_dir_if_exists(old_pkg, new_pkg)
        # com/larp/obf -> lol/lunexsolutions/obf
        old_obf = base / "com" / "larp" / "obf"
        new_obf = base / "lol" / "lunexsolutions" / "obf"
        if old_obf.exists() and not new_obf.exists():
            moves.append((old_obf, new_obf))
            move_dir_if_exists(old_obf, new_obf)
        # com/larp/updater -> lol/lunexsolutions/updater
        old_updater = base / "com" / "larp" / "updater"
        new_updater = base / "lol" / "lunexsolutions" / "updater"
        if old_updater.exists() and not new_updater.exists():
            moves.append((old_updater, new_updater))
            move_dir_if_exists(old_updater, new_updater)
        # loose larp/ dir
        old_loose = base / "larp"
        new_loose = base / "lunex"
        if old_loose.exists() and not new_loose.exists():
            moves.append((old_loose, new_loose))
            move_dir_if_exists(old_loose, new_loose)
        # assets/larp-client -> assets/lunexsolutions
        old_assets = base / "assets" / "larp-client"
        new_assets = base / "assets" / "lunexsolutions"
        if old_assets.exists() and not new_assets.exists():
            moves.append((old_assets, new_assets))
            move_dir_if_exists(old_assets, new_assets)
        # assets/lunexsolutions/shaders/larp -> .../shaders/lunex
        old_sh = base / "assets" / "lunexsolutions" / "shaders" / "larp"
        new_sh = base / "assets" / "lunexsolutions" / "shaders" / "lunex"
        if old_sh.exists() and not new_sh.exists():
            moves.append((old_sh, new_sh))
            move_dir_if_exists(old_sh, new_sh)

    # residual empty com/ and com/larp/ cleanup
    for base in [JAVA_ROOT, RES_ROOT]:
        for stray in [base / "com" / "larp", base / "com"]:
            if stray.exists() and stray.is_dir():
                try:
                    stray.rmdir()  # only if empty
                except OSError:
                    pass

    # resource file renames
    file_moves = [
        (RES_ROOT / "larpclient.mixins.json", RES_ROOT / "lunexsolutions.mixins.json"),
        (RES_ROOT / "larpclient.accesswidener", RES_ROOT / "lunexsolutions.accesswidener"),
        (JAVA_ROOT / "larpclient.mixins.json", JAVA_ROOT / "lunexsolutions.mixins.json"),
        (JAVA_ROOT / "larp-version.properties", JAVA_ROOT / "lunex-version.properties"),
        (RES_ROOT / "larp-version.properties", RES_ROOT / "lunex-version.properties"),
        (RES_ROOT / "LICENSE_LarpClient-1.21.11", RES_ROOT / "LICENSE_LunexSolutions-1.21.11"),
        (ROOT / "build" / "resources" / "main" / "LICENSE_LarpClient-1.21.11",
         ROOT / "build" / "resources" / "main" / "LICENSE_LunexSolutions-1.21.11"),
    ]
    for old, new in file_moves:
        if old.exists() and not new.exists():
            moves.append((old, new))
            move_file_if_exists(old, new)

    # updater jar rename (payload file, not a java class)
    for base in [JAVA_ROOT, RES_ROOT]:
        for jar in [
            base / "assets" / "lunexsolutions" / "updates" / "LarpUpdater.jar",
            base / "assets" / "larp-client" / "updates" / "LarpUpdater.jar",
        ]:
            if jar.exists():
                new_jar = jar.with_name("LunexUpdater.jar")
                if not new_jar.exists():
                    moves.append((jar, new_jar))
                    move_file_if_exists(jar, new_jar)
    return moves


def rename_obfuscated_classes() -> list[tuple[str, str]]:
    renamed: list[tuple[str, str]] = []
    new_pkg_root = JAVA_ROOT / "lol" / "lunexsolutions"
    if not new_pkg_root.exists():
        return renamed

    # Pass A: hand-curated overrides -> real-name files.
    for rel_old, new_class in OVERRIDES.items():
        old_rel = rel_old.replace("com/larpclient", "lol/lunexsolutions")
        old_path = JAVA_ROOT / old_rel
        if not old_path.exists():
            continue
        new_name = f"{new_class}.java"
        new_path = old_path.with_name(new_name)
        if new_path.exists():
            continue
        text = old_path.read_text(encoding="utf-8")
        # rewrite the class/record/enum/interface identifier inside the file.
        decl = CLASS_DECL_RE.search(text)
        if decl:
            old_ident = decl.group(2)
            # Replace the declaration line's identifier only (first occurrence after kind kw).
            text = re.sub(
                rf"(\b(?:class|interface|enum|record)\s+){old_ident}\b",
                rf"\1{new_class}",
                text,
                count=1,
            )
            # Rename constructors (matching old identifier) and static self-references.
            text = re.sub(rf"\b{old_ident}\b", new_class, text)
        new_path.write_text(text, encoding="utf-8")
        old_path.unlink()
        renamed.append((old_rel, f"lol/lunexsolutions/{rel_old.split('com/larpclient/', 1)[1].rsplit('/', 1)[0]}/{new_name}" if '/' in rel_old.split('com/larpclient/', 1)[1] else f"lol/lunexsolutions/{new_name}"))

        # Update references across the tree: old simple name only replaces if it
        # was referenced via import OR as a type token. For obfuscated single-
        # letter classes a global word-boundary replace is lossy (var "a" etc.).
        # We rely on the fact that intra-package references use the simple name,
        # and other packages import it — so we rewrite imports + fully qualified
        # usages precisely. Simple-name refs *inside the file* were already
        # rewritten above; for other files we only touch imports/fqn.
        orig_fqn_old = rel_old.replace("/", ".").removesuffix(".java")  # com.larpclient.a
        new_fqn = ("lol.lunexsolutions." + rel_old.split("com/larpclient/", 1)[1]
                   .removesuffix(".java").rsplit(".", 1)[0]
                   .replace("/", "."))
        if new_fqn.endswith("."):
            new_fqn = new_fqn[:-1]
        if "/" in rel_old.split("com/larpclient/", 1)[1]:
            sub = rel_old.split("com/larpclient/", 1)[1].rsplit("/", 1)[0].replace("/", ".")
            new_fqn_full = f"lol.lunexsolutions.{sub}.{new_class}"
        else:
            new_fqn_full = f"lol.lunexsolutions.{new_class}"

        for java_file in JAVA_ROOT.rglob("*.java"):
            try:
                body = java_file.read_text(encoding="utf-8")
            except Exception:
                continue
            # rewrite fully qualified references (any surviving "com.larpclient.a")
            orig_pattern = rf"\b{re.escape(orig_fqn_old)}\b"
            lunex_old_fqn = orig_fqn_old.replace("com.larpclient", "lol.lunexsolutions")
            new_body = re.sub(orig_pattern, new_fqn_full, body)
            new_body = re.sub(rf"\b{re.escape(lunex_old_fqn)}\b", new_fqn_full, new_body)
            if new_body != body:
                java_file.write_text(new_body, encoding="utf-8")
    return renamed


METHOD_DECL_RE = re.compile(
    r"^\s*(?:public|protected|private|static|final|abstract|default|synchronized|native|\s)+"
    r"(?:<[^>]+>\s+)?(?:[A-Za-z_$][\w$<>\[\],\s.]*?\s+)?"
    r"([a-zA-Z_$][\w$]*)\s*\([^;{]*\)\s*(?:throws\s+[^{;]+)?\s*[{;]",
    re.MULTILINE,
)
EXTENDS_IMPL_RE = re.compile(
    r"\b(?:extends|implements)\s+([A-Za-z_$][\w$<>\[\]., ]*?)(?=\s*(?:\{|,|$))"
)


def _camel(parts: list[str]) -> str:
    # PascalCase join from normalized tokens
    out: list[str] = []
    for p in parts:
        if not p:
            continue
        out.append(p[0].upper() + p[1:])
    return "".join(out)


def _tidy_method(name: str) -> str:
    # strip residual larp prefix if the camel-regex missed it (safety)
    if name.startswith("larp") and len(name) > 4:
        name = name[4] + name[5:] if name[4].isupper() else name[4:]
    # if name is itself a one-letter garbage like "jAsVoid", stay away
    if re.fullmatch(r"[a-z][A-Z][A-Za-z]+", name):
        return ""
    return name


def _pick_two_letter_class_name(text: str, fallback: str) -> str:
    # Take any extends/implements target that looks like a minecraft class or a
    # project class — use its simple name.
    marker = ""
    m_ext = EXTENDS_IMPL_RE.search(text)
    if m_ext:
        raw = m_ext.group(1).strip().split("<", 1)[0].strip()
        raw = raw.split(",", 1)[0].strip()
        raw = raw.rsplit(".", 1)[-1]
        if raw and raw not in {"Object", "Record"}:
            marker = raw

    # Collect method names (ignore constructors; we match on the decl regex).
    methods: list[str] = []
    for mm in METHOD_DECL_RE.finditer(text):
        n = _tidy_method(mm.group(1))
        if not n:
            continue
        if n in {"equals", "hashCode", "toString", "clone", "getClass",
                 "notify", "notifyAll", "wait", "finalize"}:
            continue
        methods.append(n)

    dominant_method = ""
    if methods:
        # Prefer a non-accessor named method.
        for m in methods:
            if m.startswith(("get", "set", "is")) and len(m) <= 6:
                continue
            dominant_method = m
            break
        if not dominant_method:
            dominant_method = methods[0]

    pieces: list[str] = []
    if marker:
        pieces.append(marker.lstrip("_"))
    if dominant_method:
        # Camel-case method name to a noun tail: applyJoints -> ApplyJoints
        pieces.append(dominant_method[0].upper() + dominant_method[1:])
    if not pieces:
        return f"Component_{fallback.upper()}"
    stitched = _camel(pieces)
    # Dedupe repeated chunks in the stitched result.
    stitched = re.sub(r"(.+?)\1+", r"\1", stitched)
    # Ensure stable, legal identifier.
    stitched = re.sub(r"[^A-Za-z0-9_]", "", stitched)
    if not stitched or stitched[0].isdigit():
        stitched = f"Component_{fallback.upper()}"
    return stitched


SHORT_OBF_FILE_RE = re.compile(r"^[a-z][a-z0-9]\.java$")


def rename_short_obfuscated_classes() -> list[tuple[Path, Path]]:
    renamed: list[tuple[Path, Path]] = []
    new_pkg_root = JAVA_ROOT / "lol" / "lunexsolutions"
    if not new_pkg_root.exists():
        return renamed

    # Build a reservation set from existing names so we don't collide.
    used: set[str] = set()
    for p in new_pkg_root.rglob("*.java"):
        used.add(p.stem)

    short_files: list[Path] = []
    for p in new_pkg_root.rglob("*.java"):
        if SHORT_OBF_FILE_RE.fullmatch(p.name):
            short_files.append(p)

    rename_map: dict[str, str] = {}
    for old_path in short_files:
        try:
            text = old_path.read_text(encoding="utf-8")
        except Exception:
            continue
        decl = CLASS_DECL_RE.search(text)
        if not decl:
            continue
        old_ident = decl.group(2)
        new_class = _pick_two_letter_class_name(text, fallback=old_path.stem)
        # Ensure uniqueness.
        candidate = new_class
        suffix = 2
        while candidate in used:
            candidate = f"{new_class}{suffix}"
            suffix += 1
        used.add(candidate)
        new_path = old_path.with_name(f"{candidate}.java")
        # Rewrite declaration + self references inside this file.
        updated = re.sub(
            rf"(\b(?:class|interface|enum|record)\s+){old_ident}\b",
            rf"\1{candidate}",
            text,
            count=1,
        )
        updated = re.sub(rf"\b{old_ident}\b", candidate, updated)
        new_path.write_text(updated, encoding="utf-8")
        old_path.unlink()
        renamed.append((old_path, new_path))
        rename_map[old_ident] = candidate

    # Rewrite references across the tree: inside com.lunexsolutions / lol.lunexsolutions
    # package, these short identifiers are referenced by simple name. We rewrite
    # only package-mate files.
    if rename_map:
        for java_file in new_pkg_root.rglob("*.java"):
            try:
                body = java_file.read_text(encoding="utf-8")
            except Exception:
                continue
            new_body = body
            for old_ident, new_ident in rename_map.items():
                # Word-boundary replace. The risk of colliding with a local var
                # named "aj" or similar is real but low in a decompiled tree
                # because decompilers emit arg<N> / local<N>; we already renamed
                # varN -> argN earlier.
                new_body = re.sub(rf"\b{re.escape(old_ident)}\b", new_ident, new_body)
            if new_body != body:
                java_file.write_text(new_body, encoding="utf-8")
    return renamed


def pass_param_rename() -> int:
    count = 0
    for java_file in JAVA_ROOT.rglob("*.java"):
        try:
            text = java_file.read_text(encoding="utf-8")
        except Exception:
            continue
        new = text
        for rx, repl in PARAM_SUBS:
            new = rx.sub(repl, new)
        if new != text:
            java_file.write_text(new, encoding="utf-8")
            count += 1
    return count


def patch_build_files() -> None:
    gp = ROOT / "gradle.properties"
    if gp.exists():
        text = gp.read_text(encoding="utf-8")
        text = text.replace("com.larpclient", "lol.lunexsolutions")
        text = text.replace("com.lunexsolutions", "lol.lunexsolutions")
        text = text.replace("LarpClient", "LunexSolutions")
        gp.write_text(text, encoding="utf-8")
    sg = ROOT / "settings.gradle"
    if sg.exists():
        text = sg.read_text(encoding="utf-8")
        text = text.replace("'LarpClient'", "'LunexSolutions'")
        text = text.replace('"LarpClient"', '"LunexSolutions"')
        sg.write_text(text, encoding="utf-8")


def patch_fabric_mod_json() -> None:
    for candidate in [RES_ROOT / "fabric.mod.json", JAVA_ROOT / "fabric.mod.json"]:
        if not candidate.exists():
            continue
        data = json.loads(candidate.read_text(encoding="utf-8"))
        data["id"] = "lunexsolutions"
        data["name"] = "LunexSolutions"
        data["icon"] = "assets/lunexsolutions/icon.png"
        data["description"] = "LunexSolutions.lol — utility client (open sourced)."
        data["authors"] = ["LunexSolutions"]
        data["license"] = "LicenseRef-LunexSolutions-EULA"
        data.setdefault("contact", {})
        data["contact"]["homepage"] = "https://lunexsolutions.lol"
        data["entrypoints"] = {"client": ["lol.lunexsolutions.LunexSolutions"]}
        data["mixins"] = ["lunexsolutions.mixins.json", "fake-spawner.mixins.json"]
        data["accessWidener"] = "lunexsolutions.accesswidener"
        candidate.write_text(json.dumps(data, indent=2), encoding="utf-8")


def rename_pascal_larp_files() -> list[tuple[Path, Path]]:
    """Rename any residual files whose stem starts with LARP / Larp (case-sensitive)."""
    renamed: list[tuple[Path, Path]] = []
    root = JAVA_ROOT / "lol" / "lunexsolutions"
    if not root.exists():
        return renamed
    for p in root.rglob("*.java"):
        stem = p.stem
        new_stem = None
        if stem == "LARP":
            new_stem = "LUNEX"
        elif stem.startswith("LARP"):
            new_stem = "LUNEX" + stem[4:]
        elif stem.startswith("Larp") and stem != "Larp":
            new_stem = "Lunex" + stem[4:]
        if new_stem and new_stem != stem:
            new_path = p.with_name(new_stem + ".java")
            if not new_path.exists():
                p.rename(new_path)
                renamed.append((p, new_path))
    return renamed


def main() -> int:
    if not JAVA_ROOT.exists():
        print(f"missing {JAVA_ROOT}", file=sys.stderr)
        return 2
    print(f"[lunexify] root: {ROOT}")

    # 1. Rename directories first so paths are stable.
    moves = rename_known_paths()
    for old, new in moves:
        print(f"  mv  {old.relative_to(ROOT)}  ->  {new.relative_to(ROOT)}")

    # 2. Textual rebrand.
    touched = rewrite_text_tree(ROOT / "src")
    print(f"  rewrote text in {touched} files under src/")

    touched_root = 0
    for p in [ROOT / "build.gradle", ROOT / "settings.gradle", ROOT / "gradle.properties"]:
        if p.exists():
            original = p.read_text(encoding="utf-8")
            updated = apply_subs(original)
            if updated != original:
                p.write_text(updated, encoding="utf-8")
                touched_root += 1
    print(f"  rewrote text in {touched_root} gradle files")

    patch_build_files()
    patch_fabric_mod_json()
    print("  patched gradle metadata + fabric.mod.json")

    # 3. Rename single-letter obfuscated classes.
    renamed = rename_obfuscated_classes()
    for old, new in renamed:
        print(f"  class {old}  ->  {new}")
    print(f"  renamed {len(renamed)} obfuscated classes")

    # 3b. Rename two-letter obfuscated classes via signature heuristics.
    short_renamed = rename_short_obfuscated_classes()
    for old_path, new_path in short_renamed:
        try:
            rel_old = old_path.relative_to(ROOT)
            rel_new = new_path.relative_to(ROOT)
        except ValueError:
            rel_old, rel_new = old_path, new_path
        print(f"  short  {rel_old}  ->  {rel_new}")
    print(f"  renamed {len(short_renamed)} short-obfuscated classes")

    # 4. varN -> argN parameter deobfuscation.
    pr = pass_param_rename()
    print(f"  deobfuscated params in {pr} files")

    # 4b. Final file-level rename for LARP*/Larp* stragglers.
    pascal_renamed = rename_pascal_larp_files()
    for old_path, new_path in pascal_renamed:
        print(f"  file   {old_path.relative_to(ROOT)}  ->  {new_path.relative_to(ROOT)}")
    print(f"  renamed {len(pascal_renamed)} LARP-prefixed files")

    # 5. Second text sweep now that declarations + files are stable.
    touched2 = rewrite_text_tree(ROOT / "src")
    patch_build_files()
    patch_fabric_mod_json()
    print(f"  final text sweep rewrote {touched2} files")

    print("[lunexify] done.")
    return 0


if __name__ == "__main__":
    sys.exit(main())

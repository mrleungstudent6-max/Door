#!/usr/bin/env python3
"""Prepares the files for CurseForge from the version table of README.md.

  tools/curseforge.py table                the upload table of docs/CURSEFORGE.md
  tools/curseforge.py zip <project id>     build/curseforge/UltimateDoors-<version>_projectid-<id>.zip with the renamed jars
"""
import os, re, sys, zipfile

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))


def files():
    """(loader, game versions, Java, jar), the newest first. A jar of two rows gets the versions of both."""
    found = {}
    for line in open(f"{ROOT}/README.md", encoding="utf-8"):
        cells = [c.strip() for c in line.strip().strip("|").split("|")]
        if len(cells) != 4 or "release/" not in line: continue
        versions = cells[0].strip("*").split("、")
        for loader, cell in zip(("NeoForge", "Forge", "Fabric"), cells[1:]):
            jar = re.search(r"release/([^)]+\.jar)", cell)
            if not jar: continue
            only = re.search(r"只限 ([^）]+)", cell)
            found.setdefault((loader, jar[1]), []).extend(only[1].split("、") if only else versions)
    key = lambda v: [int(n) for n in v.split(".")] + [0]
    for (loader, jar), versions in found.items():
        major = key(versions[0]); java = 25 if major[0] > 1 else 21 if major >= [1, 20, 5] else 17
        yield loader, sorted(versions, key=key, reverse=True), java, jar


def new_name(loader, jar, id):
    mc, version = re.fullmatch(r"UltimateDoors-\w+-(.+)-(\d+\.\d+\.\d+)\.jar", jar).groups()
    return f"{loader}{mc}-UltimateDoors-{version}_projectid-{id}.jar"


if __name__ == "__main__":
    if sys.argv[1:] == ["table"]:
        print("| 檔案 Jar | Game versions | Loader | Java | Required dependency |\n|---|---|---|---|---|")
        for loader, versions, java, jar in files(): print(f"| `{jar}` | {', '.join(versions)} | {loader} | {java} | {'Fabric API' if loader == 'Fabric' else '—'} |")
    elif sys.argv[1:2] == ["zip"] and len(sys.argv) == 3 and sys.argv[2].isdigit():
        out = f"{ROOT}/build/curseforge"; os.makedirs(out, exist_ok=True); newest = max(re.search(r"-(\d+\.\d+\.\d+)\.jar", f[3])[1] for f in files())
        path = f"{out}/UltimateDoors-{newest}_projectid-{sys.argv[2]}.zip"
        with zipfile.ZipFile(path, "w", zipfile.ZIP_STORED) as z:
            for loader, _, _, jar in files(): z.write(f"{ROOT}/release/{jar}", new_name(loader, jar, sys.argv[2]))
        with zipfile.ZipFile(path) as z: bad = z.testzip(); print(path, len(z.namelist()), "jars,", "BROKEN: " + bad if bad else "OK")
    else: sys.exit(__doc__)

#!/usr/bin/env python3
"""PC test of StoreLocale (the language the stores are asked for a game's name in).

Compiles StoreLocale.kt (Android-free) with StoreLocaleTest.kt and runs them on this machine's JVM.
The language comes from L10n.playerLocale() in the app; the mapping is the part that can be tested without a phone.
Usage: python tests/test_library/run_store_locale_test.py
"""
import shutil
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools"))
import host_load  # noqa: E402
import toolchain  # noqa: E402

WORK = ROOT / "work" / "test_store_locale"
KT = ROOT / "android-app" / "src" / "main" / "kotlin" / "com" / "K1rAQu" / "Machlator"
SOURCES = [KT / "StoreLocale.kt", Path(__file__).resolve().parent / "StoreLocaleTest.kt"]


def main() -> int:
    host_load.be_gentle()
    tc = toolchain.find(java=True, kotlin=True)
    if WORK.exists():
        shutil.rmtree(WORK)
    WORK.mkdir(parents=True)
    jar = WORK / "store_locale_test.jar"
    cmd = [str(tc.kotlinc), "-jvm-target", "17", "-nowarn", "-d", str(jar), *[str(s) for s in SOURCES]]
    print(">>", " ".join(cmd), flush=True)
    subprocess.run(cmd, check=True, env=tc.env())
    java = Path(tc.env()["JAVA_HOME"]) / "bin" / ("java.exe" if sys.platform == "win32" else "java")
    sep = ";" if sys.platform == "win32" else ":"
    run = [str(java), "-cp", f"{jar}{sep}{tc.kotlin_stdlib}", "StoreLocaleTestKt"]
    print(">>", " ".join(run), flush=True)
    return subprocess.run(run).returncode


if __name__ == "__main__":
    sys.exit(main())

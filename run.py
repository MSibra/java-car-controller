"""Prueba de escritorio. Extrae código Java de este proyecto y lo ejecuta en un directorio temporal."""
from pathlib import Path
from tempfile import TemporaryDirectory
import subprocess

ROOT = Path(__file__).resolve().parents[1]
src = (ROOT / "src/es/uvigo/disa/pai/carControl/MainControl.java").read_text(encoding="utf-8")
start = src.index("public void onMessage")
method = src[start:src.index("@Override", start)]

wrapper = Path(__file__).with_name("Probe.java.in").read_text(encoding="utf-8")
with TemporaryDirectory() as tmp:
    path = Path(tmp) / "Probe.java"
    path.write_text(wrapper.replace("/* INSERT_METHOD */", method), encoding="utf-8")
    subprocess.run(["java", "-ea", "-Dfile.encoding=UTF-8", str(path)], cwd=tmp, check=True)

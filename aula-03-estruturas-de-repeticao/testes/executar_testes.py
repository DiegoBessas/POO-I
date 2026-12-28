"""Executa programas Java de console com entradas fixas (locale pt-BR) e confere trechos esperados.
Uso: run_console_tests.py <dir_fontes> <dir_build> <arquivo_casos.json> [--verbose]
casos.json: [{"classe": "X", "entrada": "...\n", "esperado": ["trecho1", ...], "nome": "rótulo opcional"}]"""
import sys, os, json, subprocess, shutil, glob
src, build, casos = sys.argv[1], sys.argv[2], sys.argv[3]
verbose = "--verbose" in sys.argv
env = {k:v for k,v in os.environ.items() if k not in ("JAVA_TOOL_OPTIONS","_JAVA_OPTIONS")}; env["LC_ALL"]="C.UTF-8"
shutil.rmtree(build, ignore_errors=True); os.makedirs(build)
JOPT = ["-Duser.language=pt", "-Duser.country=BR", "-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8", "-Djava.awt.headless=true"]
bad = 0; total = 0; log = []
fontes = sorted(glob.glob(os.path.join(src, "**", "*.java"), recursive=True))
for f in fontes:
    d = os.path.join(build, os.path.basename(f)[:-5]); os.makedirs(d, exist_ok=True)
    r = subprocess.run(["javac","-J-Dfile.encoding=UTF-8","-J-Dsun.jnu.encoding=UTF-8","-encoding","UTF-8","-Xlint:none","-d",d,f],capture_output=True,text=True,env=env)
    if r.returncode: 
        print("COMPILA?  NAO ", os.path.basename(f), (r.stderr.strip().splitlines() or [""])[-3:][0:1]); bad += 1
print(f"compilados: {len(fontes)-bad}/{len(fontes)}")
for c in json.load(open(casos)):
    total += 1; cls = c["classe"]; d = os.path.join(build, cls)
    p = subprocess.run(["java"]+JOPT+["-cp",d,cls],input=c.get("entrada",""),capture_output=True,text=True,env=env,timeout=30)
    out = p.stdout + p.stderr
    out = "\n".join(l for l in out.splitlines() if not l.startswith("Picked up"))
    falhas = [e for e in c.get("esperado",[]) if e not in out]
    nega = [e for e in c.get("proibido",[]) if e in out]
    ok = not falhas and not nega and (p.returncode == 0 or c.get("aceita_erro"))
    if not ok: bad += 1
    print(("OK   " if ok else "FALHA"), c.get("nome", cls), ("" if ok else f"-> faltou {falhas} proibido {nega} rc={p.returncode}"))
    if verbose or not ok: print("      | " + out.replace("\n", "\n      | ")[:1400])
print(f"\n{total-bad if bad<=total else 0}/{total} casos OK" if False else f"\ncasos: {total}  falhas totais (compilação+execução): {bad}")
sys.exit(1 if bad else 0)

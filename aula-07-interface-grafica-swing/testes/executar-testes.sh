#!/usr/bin/env bash
# Testa as telas e a calculadora da Aula 7 (Swing).
#   bash testes/executar-testes.sh            -> testa a pasta resolucao/ (versão corrigida)
#   bash testes/executar-testes.sh original   -> testa resolucao-original/ (mostra os casos de borda que falham)
#   bash testes/executar-testes.sh capturas   -> além de testar, salva PNGs das telas em capturas/ (sobrescreve)
# Requer JDK 17+ e ambiente gráfico (ou xvfb no Linux).
set -u
AQUI="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"; RAIZ="$AQUI/.."
PASTA="resolucao"; ARG=""
for a in "$@"; do case "$a" in original) PASTA="resolucao-original";; capturas) ARG="$RAIZ/capturas";; esac; done
# Em Linux sem monitor (servidor/CI) usa um display virtual; em Windows/macOS/Linux com desktop roda direto.
if [ "$(uname -s)" = "Linux" ] && [ -z "${DISPLAY:-}" ]; then
  if command -v xvfb-run >/dev/null 2>&1; then EXEC="xvfb-run -a"; else echo "Sem ambiente gráfico: instale o xvfb (sudo apt install xvfb)."; exit 2; fi
else EXEC=""; fi
OUT="$(mktemp -d)"
javac -encoding UTF-8 -d "$OUT" "$RAIZ/$PASTA"/*.java "$AQUI/TesteInterfaces.java" || exit 1
$EXEC java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp "$OUT" TesteInterfaces $ARG 2>&1 | grep -v '^Picked up'
rc=${PIPESTATUS[0]}; rm -rf "$OUT"; exit $rc

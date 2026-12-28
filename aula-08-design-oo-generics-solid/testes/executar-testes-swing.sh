#!/usr/bin/env bash
# Testa as telas Swing da Aula 8 (Questão 5 MVC, Questão 10 TelaSimples, Questão 12 CadastroAluno).
# Requer JDK 17+ e ambiente gráfico (ou xvfb no Linux). Uso: bash testes/executar-testes-swing.sh
set -u
AQUI="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"; L="$AQUI/../resolucao/lista"
# Em Linux sem monitor (servidor/CI) usa um display virtual; em Windows/macOS/Linux com desktop roda direto.
if [ "$(uname -s)" = "Linux" ] && [ -z "${DISPLAY:-}" ]; then
  if command -v xvfb-run >/dev/null 2>&1; then EXEC="xvfb-run -a"; else echo "Sem ambiente gráfico: instale o xvfb (sudo apt install xvfb)."; exit 2; fi
else EXEC=""; fi
OUT="$(mktemp -d)"
javac -encoding UTF-8 -d "$OUT" "$L"/q05-mvc/*.java "$L"/q10-tela-simples/*.java "$L"/q12-cadastro-aluno/*.java "$AQUI/TesteTelasAula8.java" || exit 1
$EXEC java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp "$OUT" TesteTelasAula8 2>&1 | grep -v '^Picked up'
rc=${PIPESTATUS[0]}; rm -rf "$OUT"; exit $rc

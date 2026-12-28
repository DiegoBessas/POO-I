#!/usr/bin/env bash
# Testa o método salvarAluno() da InterfaceTela3 SEM precisar de MySQL nem do .jar do driver:
# a classe Conexao é substituída por testes/ConexaoFalsa.java, que anota o SQL e os parâmetros enviados.
# Requer JDK 17+ e ambiente gráfico (ou xvfb no Linux). Uso: bash testes/executar-testes.sh
set -u
AQUI="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"; P="$AQUI/../resolucao/CadastroAlunos"
# Em Linux sem monitor (servidor/CI) usa um display virtual; em Windows/macOS/Linux com desktop roda direto.
if [ "$(uname -s)" = "Linux" ] && [ -z "${DISPLAY:-}" ]; then
  if command -v xvfb-run >/dev/null 2>&1; then EXEC="xvfb-run -a"; else echo "Sem ambiente gráfico: instale o xvfb (sudo apt install xvfb)."; exit 2; fi
else EXEC=""; fi
OUT="$(mktemp -d)"; mkdir -p "$OUT/src" "$OUT/classes"
cp "$AQUI/ConexaoFalsa.java" "$OUT/src/Conexao.java"          # o substituto precisa se chamar Conexao
javac -encoding UTF-8 -d "$OUT/classes" "$OUT/src/Conexao.java" "$P/src/InterfaceTela3.java" "$AQUI/TesteSalvarAluno.java" || exit 1
$EXEC java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp "$OUT/classes" TesteSalvarAluno 2>&1 | grep -v '^Picked up'
rc=${PIPESTATUS[0]}; rm -rf "$OUT"; exit $rc

#!/usr/bin/env bash
# Compila os projetos desta aula e confere a saída de cada programa com a saída esperada.
# Uso (a partir de qualquer pasta):  bash testes/executar-testes.sh
# Requer: JDK 17+ no PATH (javac/java). Funciona em Linux, macOS e Git Bash (Windows).
set -u
AQUI="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
RES="$AQUI/../resolucao"
OUT="$(mktemp -d)"
JOPT="-Duser.language=pt -Duser.country=BR -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8"
falhas=0
rodar() {  # rodar <nome> <pasta-src> <classe> <entrada> <saida-esperada>
  local nome="$1" src="$2" classe="$3" entrada="$4" esperada="$5"
  local bin="$OUT/$nome"; mkdir -p "$bin"
  if ! javac -encoding UTF-8 -d "$bin" $(find "$src" -name '*.java') 2>"$OUT/erro.txt"; then
    echo "FALHA (não compila): $nome"; cat "$OUT/erro.txt"; falhas=$((falhas+1)); return
  fi
  java $JOPT -cp "$bin" "$classe" < "$entrada" 2>&1 | grep -v '^Picked up' > "$OUT/$nome.saida"
  if diff -q "$OUT/$nome.saida" "$esperada" >/dev/null; then echo "OK    $nome"
  else echo "FALHA (saída diferente): $nome"; diff "$OUT/$nome.saida" "$esperada" | head -10; falhas=$((falhas+1)); fi
}
rodar funcionarios "$RES/CalculoProdutos/src" application.Program "$AQUI/entrada-funcionarios.txt" "$AQUI/saida-esperada-funcionarios.txt"
rodar produtos "$RES/CalculoProdutos-original-corrigido/src" application.Program "$AQUI/entrada-produtos.txt" "$AQUI/saida-esperada-produtos.txt"
rodar veiculos "$RES/desafio-cadastro-veiculos/src" Program "$AQUI/entrada-veiculos.txt" "$AQUI/saida-esperada-veiculos.txt"
rm -rf "$OUT"; [ $falhas -eq 0 ] && echo "Todos os testes passaram." || { echo "$falhas teste(s) com falha."; exit 1; }

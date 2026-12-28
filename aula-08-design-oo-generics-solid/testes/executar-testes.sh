#!/usr/bin/env bash
# Compila os programas desta aula e confere a saída de cada um com a saída esperada (arquivos saida-esperada-*.txt).
# Uso (a partir de qualquer pasta):  bash testes/executar-testes.sh
# Requer: JDK 17+ no PATH. Funciona em Linux, macOS e Git Bash (Windows).
# As telas Swing (Q5, Q10, Q12) são testadas à parte por TesteTelasAula8.java (veja o README da aula).
set -u
AQUI="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
RES="$AQUI/../resolucao"
OUT="$(mktemp -d)"
JOPT="-Duser.language=pt -Duser.country=BR -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8"
falhas=0
compila() {  # compila <nome> <pasta-src>   (apenas confere que compila)
  local nome="$1" src="$2"; local bin="$OUT/c_$nome"; mkdir -p "$bin"
  if javac -encoding UTF-8 -d "$bin" $(find "$src" -name '*.java') 2>"$OUT/erro.txt"; then echo "OK    compila: $nome"
  else echo "FALHA (não compila): $nome"; cat "$OUT/erro.txt"; falhas=$((falhas+1)); fi
}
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
rodar mn1-funcionarios-departamento "$RES/mao-na-massa-5/1-funcionarios-departamento" GestaoMain /dev/null "$AQUI/saida-esperada-mn1-funcionarios-departamento.txt"
rodar mn2-pedido "$RES/mao-na-massa-5/2-pedido-itens-produto" PedidoMain /dev/null "$AQUI/saida-esperada-mn2-pedido.txt"
rodar mn3-despertador "$RES/mao-na-massa-5/3-relogio-despertador" DespertadorMain /dev/null "$AQUI/saida-esperada-mn3-despertador.txt"
rodar mn4-automovel "$RES/mao-na-massa-5/4-automovel-motor-pneus" AutomovelMain /dev/null "$AQUI/saida-esperada-mn4-automovel.txt"
rodar q06-q07-funcionarios "$RES/lista/q06-q07-funcionarios-polimorfismo" MainFuncionarios /dev/null "$AQUI/saida-esperada-q06-q07-funcionarios.txt"
rodar q08-carro-motor "$RES/lista/q08-carro-motor" MainCarro /dev/null "$AQUI/saida-esperada-q08-carro-motor.txt"
rodar q09-departamento "$RES/lista/q09-departamento-professor" MainDepartamento /dev/null "$AQUI/saida-esperada-q09-departamento.txt"
rodar q11-biblioteca "$RES/lista/q11-biblioteca" MainBiblioteca /dev/null "$AQUI/saida-esperada-q11-biblioteca.txt"
rodar parte-ii-testadora "$RES/parte-ii-avaliativo" Testadora /dev/null "$AQUI/saida-esperada-parte-ii-testadora.txt"
compila teoria-q01 "$RES/lista/teoria/q01-fragile-base-class"
compila teoria-q02 "$RES/lista/teoria/q02-polimorfismo-parametrico-x-subtipagem"
compila teoria-q03 "$RES/lista/teoria/q03-composicao-estrategia-bonus"
compila teoria-q04 "$RES/lista/teoria/q04-agregacao-x-composicao"
compila q05-mvc "$RES/lista/q05-mvc"
compila q10-tela-simples "$RES/lista/q10-tela-simples"
compila q12-cadastro-aluno "$RES/lista/q12-cadastro-aluno"
rm -rf "$OUT"; [ $falhas -eq 0 ] && echo "Todos os testes passaram." || { echo "$falhas teste(s) com falha."; exit 1; }

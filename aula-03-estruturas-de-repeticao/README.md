# Aula 03 — Estruturas de repetição

Terceira aula da disciplina de **Programação Orientada a Objetos I**. Revisa **arrays** (vetores) e as **estruturas de repetição** `while` e `for` em Java e traz uma lista de **15 exercícios**: repetir mensagens, somar sequências, ler dados de 10 ou 20 pessoas, achar o menor valor, imprimir a tabuada, contar números por faixa e somar até o usuário digitar um número negativo.

## Contexto

| Item | Detalhe |
|---|---|
| Disciplina | Programação Orientada a Objetos I |
| Instituição | FANS — Faculdade de Nova Serrana |
| Período | 3º período, Engenharia de Software |
| Professor | Felipe de Paula Oliveira |
| Linguagem | Java (compilado e testado com o OpenJDK 21) |
| Material de origem | Slides *Array e Estruturas de Repetição* (PDF), enunciado da lista de 15 exercícios (PDF), 15 programas Java e slides da editora do Deitel sobre arrays e `ArrayList` (**não incluídos**) |

## Conteúdo desta pasta

```
aula-03-estruturas-de-repeticao/
├── README.md
├── material/                                   # originais, sem alterações
│   ├── estruturas-de-repeticao.pdf             # slides: array, while, for
│   └── enunciado-lista-revisao-repeticao.pdf   # os 15 exercícios
├── resolucao/                                  # 15 programas, já corrigidos
├── resolucao-original/                         # os mesmos 15 arquivos, como foram feitos na aula
└── testes/
    ├── casos.json                              # 15 casos de teste
    └── executar_testes.py
```

Os slides da editora *aula05-arraysearrayslist-deitel.pdf* que acompanhavam esta aula **não foram incluídos** (material protegido da editora do livro). O assunto está no capítulo de arrays e `ArrayList` do Deitel.

## Conceitos

### Array (vetor)

Um **array** guarda vários valores do **mesmo tipo** em uma única variável, cada um acessado por um **índice que começa em 0**.

```java
int[] numeros = new int[5];     // cinco posições: numeros[0] ... numeros[4]
numeros[0] = 10;
numeros[1] = 20;
System.out.println(numeros.length);   // 5 (tamanho do array)
```

### `while` e `for`

```java
// while: repete ENQUANTO a condição for verdadeira (número de repetições não conhecido de antemão)
while (true) {                       // laço "infinito" interrompido por break
    int valor = scanner.nextInt();
    if (valor < 0) break;            // condição de parada (sentinela)
    soma += valor;
}

// for: contador com início, condição e passo (número de repetições conhecido)
for (int i = 1; i <= 20; i++) {
    System.out.println(i + " - Gosto de Estudar Algoritmos!");
}

// for-each: percorre todos os elementos de um array
for (int numero : numeros) {
    if (numero % 2 == 0) System.out.println(numero);
}
```

Regra prática usada nos exercícios: **`for`** quando o número de repetições é conhecido (10 pessoas, 20 números); **`while`** quando a parada depende do que o usuário digita (um número negativo).

## Atividades práticas — os 15 exercícios (`resolucao/`)

| # | Enunciado (resumo) | Arquivo |
|---|---|---|
| 1 | Exibir 20 vezes uma mensagem | `Vintes_Vezes_Amo_Algoritmos.java` |
| 2 | Soma dos números de 1 a 15 (= 120) | `Soma_Numeros_Um_A_Quinze.java` |
| 3 | Ler o nome e escrevê-lo 10 vezes | `Escrever_Nome_Usuario_Dez_Vezes.java` |
| 4 | Ler o nome e um número N; escrever o nome N vezes | `Escrever_Nome_Usuario_N_Vezes.java` |
| 5 | Ler 10 números e somá-los | `Escrever_E_Somar_Numeros_Dez_Vezes.java` |
| 6 | Ler a idade de 20 pessoas e somar | `Ler_Somar_Idade_Vinte_Pessoas.java` |
| 7 | Média das idades de 20 pessoas | `Ler_Fazer_Media_Idade_Vinte_Pessoas.java` |
| 8 | Quantas das 20 pessoas são maiores de idade | `Ler_Idade_Definir_Maioridade_Vinte_Pessoas.java` |
| 9 | Nome e idade de 10 pessoas; exibir o nome da mais nova | `Ler_Nome_Idade_Dez_Pessoas_Exibir_Nome_Mais_Novo.java` |
| 10 | Tabuada de um número | `Ler_Numero_Fazer_Tabuada.java` |
| 11 | Quantos de 20 números são maiores que 8 | `Ler_Vinte_Numeros_Mostar_Maiores_Que_Oito.java` |
| 12 | Quantos de 20 números são pares | `Ler_Vinte_Numeros_Exibir_Numeros_Pares.java` |
| 13 | Quantos de 20 números estão entre 0 e 100 | `Ler_Vinte_Numeros_Dizer_Quais_Estao_Entre_Zero_E_Cem.java` |
| 14 | Quantos estão entre 0 e 100, entre 101 e 200 e acima de 200 | `Ler_Vinte_Numeros_Mostrar_Quais_Entre_Zero_A_Cem_CentoEum_A_Duzentos_Acima_Duzentos.java` |
| 15 | Somar uma sequência até o usuário digitar um número negativo | `Ler_Sequencia_Numeros_Fazer_Soma.java` |

Exemplo de execução do exercício 15 (sentinela):

```
--- Soma de Números (Digite um negativo para sair) ---
Digite um número: 5
Soma atual: 5
Digite um número: 10
Soma atual: 15
Digite um número: -1

Programa encerrado.
O resultado final da soma é: 15
```

Exemplo do exercício 14 (20 números: 0, 50, 100, 101, 150, 200, 201, 250, 8, 9, 10, 7, −5, 2, 4, 6, 1, 3, 99 e 300), já na versão corrigida:

```
Quantidade de números entre 0 e 100: 13
Quantidade de números entre 101 e 200: 3
Quantidade de números acima de 200: 3
```

(Os 20 valores digitados são listados por faixa antes de cada quantidade; aqui só aparecem os totais. Note que **0, 100 e 200 entram nas faixas**, e o −5 não entra em nenhuma.)

## Correções aplicadas

A pasta `resolucao-original/` tem os arquivos exatamente como foram feitos; `resolucao/` tem a versão corrigida. Cada ponto alterado está marcado com `// CORREÇÃO:` no código. Dos 15 programas, **5 estão iguais** nas duas pastas e **10 foram alterados**.

### Programas que não compilavam (7 arquivos)

Nestes sete arquivos a classe era fechada **antes** do `main`, que ficava solto fora dela:

```java
public class Soma_Numeros_Um_A_Quinze {
    
}
public static void main(String[] args) {   // método fora da classe: erro de compilação
    ...
}
```

No Java 21 o `javac` responde *"unnamed classes are a preview feature and are disabled by default"* (em versões anteriores, *"class, interface, enum, or record expected"*): em qualquer caso o arquivo não compila. A correção foi mover o `main` para **dentro** da classe (a chave que fecha a classe passa para o final do arquivo), sem mudar a lógica.

| Arquivo | Correção |
|---|---|
| `Vintes_Vezes_Amo_Algoritmos.java` | `main` movido para dentro da classe |
| `Soma_Numeros_Um_A_Quinze.java` | idem |
| `Escrever_Nome_Usuario_Dez_Vezes.java` | idem |
| `Escrever_Nome_Usuario_N_Vezes.java` | idem |
| `Ler_Somar_Idade_Vinte_Pessoas.java` | idem |
| `Ler_Fazer_Media_Idade_Vinte_Pessoas.java` | idem |
| `Ler_Nome_Idade_Dez_Pessoas_Exibir_Nome_Mais_Novo.java` | idem, **e** `System.console().readLine()` trocado por `Scanner` (veja abaixo) |

`System.console()` devolve `null` quando o programa roda dentro de uma IDE (VS Code, Eclipse, IntelliJ) ou com a entrada redirecionada; o primeiro `readLine()` lançaria `NullPointerException`. O `Scanner` funciona em todos os ambientes e é o que os demais exercícios já usam.

### Programas que compilavam, mas com resultado diferente do pedido (3 arquivos)

| Arquivo | Problema | Correção |
|---|---|---|
| `Ler_Vinte_Numeros_Dizer_Quais_Estao_Entre_Zero_E_Cem.java` | A condição era `numero > 0 && numero < 100`: os números **0 e 100 ficavam de fora** de "entre 0 e 100" | `numero >= 0 && numero <= 100` |
| `Ler_Vinte_Numeros_Mostrar_Quais_Entre_Zero_A_Cem_CentoEum_A_Duzentos_Acima_Duzentos.java` | As faixas eram `> 0 && < 100`, `> 100 && < 200` e `> 200`: os números **0, 100 e 200 não caíam em nenhuma faixa** | `>= 0 && <= 100`, `>= 101 && <= 200` e `> 200` (as faixas pedidas no enunciado) |
| `Escrever_E_Somar_Numeros_Dez_Vezes.java` | Mensagem final "A soma dos números **de 1 a 10** é:", mas a soma é dos 10 números **digitados** | "A soma dos números **digitados** é:" |

Para ver cada diferença: `diff resolucao-original/NomeDoArquivo.java resolucao/NomeDoArquivo.java`.

## Pontos de atenção

| Programa | Observação |
|---|---|
| `Vintes_Vezes_Amo_Algoritmos.java` | Escreve `1 - Gosto de Estudar Algoritmos!`; o enunciado diz *"Eu gosto de estudar Algoritmos!"*. É só o texto, mantido como foi feito |
| Exercícios de entrada de números | Digitar texto onde se espera número encerra o programa com `InputMismatchException`; nenhum dos 15 programas valida a entrada |
| Exercício 8 (maioridade) | Conta como maior de idade quem tem 18 anos ou mais, conforme a regra usada na aula 2 |

## Como executar e testar

Um programa isolado (a partir da pasta `resolucao`):

```bash
javac -encoding UTF-8 Ler_Numero_Fazer_Tabuada.java
java Ler_Numero_Fazer_Tabuada
```

Todos os casos de uma vez (precisa do Python 3):

```bash
python3 testes/executar_testes.py resolucao /tmp/build-aula03 testes/casos.json
```

Resultado nesta máquina, **versão corrigida: 15 de 15 arquivos compilam e 15 de 15 casos passam**. Apontando para `resolucao-original`, só **8 de 15 compilam** e **10 dos 15 casos falham** (7 por não compilar e 3 pelas mensagens e faixas descritas acima), o que mostra o efeito de cada correção.

## Referências

- Slides *Array e Estruturas de Repetição* (veja `material/`).
- DEITEL, Paul; DEITEL, Harvey. *Java: como programar*. Pearson, 2016 (instruções de controle `while`, `for` e arrays).

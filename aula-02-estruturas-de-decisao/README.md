# Aula 02 — Estruturas de decisão

Segunda aula da disciplina de **Programação Orientada a Objetos I**. É uma revisão das **estruturas de decisão** em Java (`if`, `if`/`else`, `if` aninhado e `switch`), seguida de uma lista de **17 exercícios** em que o programa lê dados, decide entre caminhos diferentes e informa o resultado: média e aprovação, bônus, empréstimo, classificação de produtos, triângulos, plano de saúde, peso ideal, estacionamento, combustível e formas de pagamento.

## Contexto

| Item | Detalhe |
|---|---|
| Disciplina | Programação Orientada a Objetos I |
| Instituição | FANS — Faculdade de Nova Serrana |
| Período | 3º período, Engenharia de Software |
| Professor | Felipe de Paula Oliveira |
| Linguagem | Java (compilado e testado com o OpenJDK 21) |
| Material de origem | Slides *Estruturas de Decisão* (PDF), enunciado da lista de 17 exercícios (PDF) e 17 programas Java |

## Conteúdo desta pasta

```
aula-02-estruturas-de-decisao/
├── README.md
├── material/                                   # originais, sem alterações
│   ├── revisao-estruturas-de-decisao.pdf       # slides: if, if-else, switch
│   └── enunciado-lista-revisao-decisao.pdf     # os 17 exercícios
├── resolucao/                                  # 17 programas, um por exercício
└── testes/
    ├── casos.json                              # 59 casos de teste
    └── executar_testes.py
```

Nesta aula **nenhum programa precisou de correção**, por isso não existe a pasta `resolucao-original/`: os arquivos de `resolucao/` são exatamente os que foram feitos na aula. As observações sobre limites de alguns programas estão em [Pontos de atenção](#pontos-de-atenção).

## Conceitos

Uma **estrutura de decisão** faz o fluxo do programa seguir caminhos diferentes conforme uma condição: "se isso acontecer, faça isto; senão, faça aquilo".

```java
if (media >= 7) {                    // if: executa se a condição for verdadeira
    System.out.println("Aprovado");
} else if (media >= 3) {             // if-else encadeado: várias faixas
    System.out.println("Exame");
} else {                             // else: todos os outros casos
    System.out.println("Reprovado");
}

switch (codigo) {                    // switch: escolhe um caminho pelo valor de uma variável
    case 1:
        System.out.println("Alimento não-perecível");
        break;                       // sem break, o Java "cai" no case seguinte
    case 2: case 3: case 4:          // vários valores para o mesmo caminho
        System.out.println("Alimento perecível");
        break;
    default:
        System.out.println("Inválido");
}
```

| Operador | Significado | Exemplo |
|---|---|---|
| `==`, `!=` | igual, diferente | `codigo == 1` |
| `>`, `>=`, `<`, `<=` | comparação | `idade >= 18` |
| `&&`, `\|\|`, `!` | E, OU, NÃO | `media >= 3 && media < 7` |

Boas práticas vistas nos exercícios: usar `else if` em vez de vários `if` independentes quando as faixas são excludentes; ordenar as faixas da mais restritiva para a menos; sempre tratar o caso "qualquer outro valor" (`else` ou `default`); comparar `char` com aspas simples (`'G'`) e `String` com `.equals()`.

## Atividades práticas — os 17 exercícios (`resolucao/`)

| # | Enunciado (resumo) | Arquivo | Exemplo testado |
|---|---|---|---|
| 1 | Média de duas avaliações; aprovado se média ≥ 7 | `Media_Final.java` | notas 8 e 6 → aprovado; 5 e 6 → reprovado |
| 2 | Idade: "maior de idade" ou "menor de idade" | `VerificarIdade.java` | 20 → maior; 15 → menor; −1 e texto → mensagem de entrada inválida |
| 3 | Maior de três inteiros diferentes | `Tres_Numeros_Inteiros.java` | 3, 9, 5 → 9 |
| 4 | Bônus de 20% (≥ 5 anos de casa) ou 10% (demais) | `Bonus_Salario.java` | R$ 1.000 e 5 anos → R$ 200,00; 4 anos → R$ 100,00 |
| 5 | Aprovar empréstimo se a parcela for ≤ 30% do salário | `Emprestimo_Bancario.java` | R$ 3.000 em 10x, salário 1.500 → aprovado; R$ 6.000 → negado |
| 6 | Classificar produto pelo código (`if`/`else`) | `Classificacao_Produto.java` | 1 não-perecível; 2–4 perecível; 5–6 vestuário; 7 higiene; 8–10 utensílios; outro inválido |
| 7 | O exercício 6 com `switch` (estrutura "Caso") | `Classificacao_Produto_Case.java` | mesmos resultados do 6 |
| 8 | Par ou ímpar | `Par_Ou_Impar.java` | 4 → PAR; 7 → ÍMPAR |
| 9 | Comissão de 10% sobre vendas > R$ 2.000; salário base R$ 1.200 | `Calculo_Comissao_Salario.java` | vendas 3.000 → comissão 300, bruto 1.500; vendas 2.000 → sem comissão |
| 10 | Triângulo: equilátero, isósceles ou escaleno | `Valores_Lado_Triangulo.java` | 3,3,3 / 3,3,4 / 3,4,5; 1,2,10 → não forma triângulo |
| 11 | Mensalidade do plano de saúde por faixa etária (tabela do enunciado) | `Mensalidade_Plano_Saude.java` | até 10 anos R$ 30; 11–29 R$ 60; 30–45 R$ 120; 46–59 R$ 150; 60+ R$ 300 |
| 12 | Peso ideal: homens (72,7·H) − 58; mulheres (62,1·H) − 44,7 | `Peso_Ideal.java` | 1,80 m M → 72,86 kg; 1,60 m F → 54,66 kg |
| 13 | Estacionamento (hora cheia): R$ 4 a 1ª hora, R$ 6 as 2 primeiras, R$ 1 por hora extra | `Valor_Estacionamento.java` | 1h → R$ 4; 1h01 → R$ 6; 3h30 → R$ 8 |
| 14 | Gasto para encher o tanque: gasolina R$ 1,80 e álcool R$ 1,00 por litro | `Gasto_Encher_Tanque.java` | G, 50 L → R$ 90; A, 50 L → R$ 50 |
| 15 | Média de duas avaliações e **apenas uma** das mensagens (tabela do enunciado) | `Calcular_Media_Nota.java` | 10 e 10 → aprovado com distinção; 8 e 6 → aprovado; 4 e 4 → exame; 2 e 1 → reprovado |
| 16 | Três notas, exame e média final (aprovado, exame, reprovado) | `Calcular_Media_Tres_Notas.java` | 5,5,5 + exame 7 → média final 6,00 → aprovado no exame |
| 17 | Preço a pagar conforme a condição de pagamento (CP 1 a 4) | `Forma_De_Pagamento.java` | R$ 100: CP1 → 90; CP2 → 95; CP3 → 100; CP4 → 110; CP 9 → inválido |

Os exercícios 11, 15 e 17 têm **tabelas que aparecem como imagem** no PDF do enunciado; os valores usados nas tabelas acima foram conferidos nas imagens e batem com o código.

Exemplo de execução do exercício 17 (com `-Duser.language=pt`, preço com vírgula):

```
Digite o preço de etiqueta do produto (PE): 100
Códigos de condição de pagamento:
CP 1: À vista em dinheiro ou cheque - 10% de desconto
CP 2: À vista com cartão de crédito - 5% de desconto
CP 3: Em 2 vezes - Preço normal sem juros
CP 4: Em 3 vezes - Preço com 10% de acréscimo

Digite o código da condição de pagamento (CP): 4

========== RESULTADO ==========
Preço de etiqueta: R$ 100,00
Condição de pagamento: Em 3 vezes (com 10% de acréscimo)
Valor a pagar: R$ 110,00
```

Exemplo do exercício 10 (triângulo):

```
Digite o primeiro lado do triângulo: 3
Digite o segundo lado do triângulo: 3
Digite o terceiro lado do triângulo: 4

Os valores 3.0, 3.0 e 4.0 formam um triângulo ISÓSCELES.
```

## Pontos de atenção

Não são erros de lógica dos exercícios, e por isso o código foi mantido como está. São limites que vale conhecer:

| Programa | Observação |
|---|---|
| `Valor_Estacionamento.java` | Assume que a **entrada e a saída são no mesmo dia**. Entrando às 23h e saindo à 1h, a diferença fica negativa e o programa mostra `-22 hora(s)` e cobra R$ 4,00. O enunciado não pede tratar a virada do dia |
| `Mensalidade_Plano_Saude.java` e `Valores_Lado_Triangulo.java` | Escrevem alguns valores com `println` de `double`, que usa **ponto** decimal (`R$ 30.0`, `3.0`), enquanto os que usam `printf` saem com vírgula. É o comportamento normal do Java em português do Brasil |
| `VerificarIdade.java` | É o único programa que trata entrada **não numérica** (texto) e idade negativa, mostrando uma mensagem em vez de encerrar com erro; nos demais, digitar texto onde se espera número encerra o programa com `InputMismatchException` |

## Como executar e testar

Um programa isolado (a partir da pasta `resolucao`):

```bash
javac -encoding UTF-8 Forma_De_Pagamento.java
java Forma_De_Pagamento      # em sistema em português, digite os decimais com vírgula (ex.: 99,90)
```

Todos os casos de uma vez (precisa do Python 3):

```bash
python3 testes/executar_testes.py resolucao /tmp/build-aula02 testes/casos.json
```

Resultado nesta máquina: **17 de 17 arquivos compilam e 59 de 59 casos passam**, incluindo os limites das faixas (por exemplo, 10 e 11 anos, 29 e 30 anos, 59 e 60 anos no plano de saúde, e 1h00 contra 1h01 no estacionamento).

## Referências

- Slides *Estruturas de Decisão* (veja `material/`). A lista cita como fonte o material didático do IFSC (indicado no próprio PDF).
- DEITEL, Paul; DEITEL, Harvey. *Java: como programar*. Pearson, 2016 (instruções de controle: `if`, `if...else` e `switch`).

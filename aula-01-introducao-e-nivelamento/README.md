# Aula 01 — Introdução e nivelamento em Java

Primeira aula da disciplina de **Programação Orientada a Objetos I**. Ela tem duas partes: a **apresentação da disciplina** com os conceitos básicos do paradigma orientado a objetos (o que é um objeto, uma classe, os quatro pilares) e um **nivelamento em Java**, uma lista de 15 exercícios que revisa o que se espera da turma antes de entrar em classes: ler dados com `Scanner`, fazer cálculos, formatar a saída e tomar uma decisão simples com `if`. Fecha com o exercício em aula da classe `Pessoa`, escrito em Java e em Python.

## Contexto

| Item | Detalhe |
|---|---|
| Disciplina | Programação Orientada a Objetos I |
| Instituição | FANS — Faculdade de Nova Serrana |
| Período | 3º período, Engenharia de Software |
| Professor | Felipe de Paula Oliveira |
| Linguagem | Java (compilado e testado com o OpenJDK 21) |
| Material de origem | 3 apresentações em PDF (ementa e conceitos), enunciado do nivelamento em PDF (15 exercícios), 15 programas Java do nivelamento e a classe `Pessoa` em Java e em Python |

## Conteúdo desta pasta

```
aula-01-introducao-e-nivelamento/
├── README.md
├── material/                                        # originais, sem alterações
│   ├── poo-aula-01-apresentacao-da-disciplina.pdf   # ementa, objetivos e conteúdo programático
│   ├── poo-introducao.pdf                           # o que é POO, definições e os 4 pilares
│   ├── desenvolvimento-oo-introducao.pdf            # pensar orientado a objetos, classes e comunicação entre objetos
│   └── enunciado-nivelamento-java.pdf               # os 15 exercícios do nivelamento
├── resolucao/                                       # já corrigida
│   ├── nivelamento/                                 # 15 programas (um por exercício)
│   └── exercicio-aula-01/                           # Pessoa.java e pessoa1.py
├── resolucao-original/                              # os mesmos arquivos, como foram feitos na aula
└── testes/
    ├── casos.json                                   # 19 casos (entradas e trechos esperados na saída)
    └── executar_testes.py                           # compila e executa todos os casos
```

`resolucao-original/` guarda os arquivos **sem alterações**; `resolucao/` guarda a versão corrigida. Só um arquivo mudou (`Cervejaria.java`, veja [Correções aplicadas](#correções-aplicadas)); os demais são idênticos nas duas pastas.

## Conceitos

### O paradigma orientado a objetos

Um **paradigma** é uma forma de enxergar o problema. Na programação **procedural** (a que se vinha fazendo), o programa é uma sequência de procedimentos que operam sobre um fluxo de dados que concentra todas as variáveis. No paradigma **orientado a objetos**, o programa é um conjunto de **objetos** que colaboram trocando mensagens, e cada objeto reúne **estado** (propriedades, como nome, peso, altura) e **comportamento** (ações, como andar, calcular, envelhecer).

| Termo | Significado |
|---|---|
| **Classe** | O molde (a "planta baixa") que descreve os atributos e os métodos que os objetos terão |
| **Objeto / instância** | Uma coisa concreta criada a partir da classe, com seus próprios valores de atributos |
| **Atributo** | Uma variável que guarda o estado do objeto |
| **Método** | Uma função que define um comportamento do objeto |

Os **quatro pilares** apresentados na aula, e vistos ao longo do semestre: **abstração**, **encapsulamento**, **herança** e **polimorfismo**. Em Java, criar um objeto é `Pessoa p = new Pessoa(...)`: `Pessoa` é o tipo (a classe), `p` é a referência e o construtor `Pessoa(...)` inicializa o estado.

### Estrutura de um programa Java de console

```java
import java.util.Scanner;                      // traz a classe Scanner (leitura do teclado)

public class Circulo {                         // o nome da classe é o nome do arquivo: Circulo.java
  public static void main(String[] args) {     // ponto de entrada: o Java começa por aqui
    Scanner sc = new Scanner(System.in);       // lê do teclado (System.in)
    System.out.print("Digite o raio: ");
    double raio = sc.nextDouble();             // nextInt(), nextDouble(), next(), nextLine()
    double area = 3.14 * raio * raio;
    System.out.printf("Área: %.2f%n", area);   // %.2f = 2 casas decimais, %n = quebra de linha
    sc.close();
  }
}
```

Pontos que aparecem nos exercícios: tipos `int` (inteiro), `double` (decimal) e `String` (texto); `System.out.print` (sem quebra de linha) e `println` (com quebra); e `printf` para formatar números.

> **Separador decimal e `Scanner`.** Em um computador configurado em português do Brasil, `nextDouble()` só aceita números com **vírgula** (`7,5`), e `printf("%.2f")` imprime com vírgula (`R$ 16,25`). Já `println(double)` imprime sempre com ponto (`16.25`). Por isso o mesmo programa pode mostrar `16.25` em uma linha e `57,00` em outra. É um comportamento do Java, não um erro do programa.

## Atividades práticas

### Os 15 exercícios do nivelamento (`resolucao/nivelamento/`)

| # | Enunciado (resumo) | Arquivo | Resultado |
|---|---|---|---|
| 1 | Restaurante a quilo: R$ 32,50 por kg; ler o peso do prato e imprimir o valor | `Restaurante.java` | 0,5 kg → R$ 16.25 |
| 2 | Cervejaria: chopp de 300 ml (R$ 12), 500 ml (R$ 15) e 800 ml (R$ 18); total da comanda | `Cervejaria.java` | 2 pequenos + 1 médio + 1 grande → R$ 57,00 (**corrigido**) |
| 3 | Área de um círculo de raio R (π = 3,14) | `Circulo.java` | |
| 4 | Padaria: pão francês R$ 0,20 e pão de queijo R$ 2,80; total do dia e 10% para investir | `Padaria.java` | 100 pães + 10 pães de queijo → R$ 48,00 e R$ 4,80 |
| 5 | Lanchonete: sanduíche com 2 fatias de queijo, 1 de presunto (50 g cada) e 1 hambúrguer (100 g); quilos a comprar | `Lanchonete.java` | |
| 6 | Cofrinho: moedas de 1, 5, 10, 25 e 50 centavos e de 1 real; total em reais | `Cofrinho.java` | |
| 7 | Segundos que já passaram desde o início do dia, dado um horário | `SegundosDoDia.java` | |
| 8 | Segundos que faltam até o fim do dia | `SegundosFaltantes.java` | |
| 9 | Time com V vitórias, E empates e D derrotas: 3 pontos por vitória, 1 por empate; ≥ 18 pontos é "BOA CAMPANHA" | `CampanhaTime.java` | |
| 10 | Aumento de 25% no salário | `AumentoSalario.java` | |
| 11 | Entrada de festa: menor de 18 anos não entra | `EntradaFesta.java` | |
| 12 | Quadrado da diferença entre A e B | `QuadradoDiferenca.java` | |
| 13 | Converter dólar para real, pedindo a cotação | `ConversaoMoeda.java` | |
| 14 | Quadrado da soma de A, B e C | `QuadradoSoma.java` | |
| 15 | Verificar se um número é múltiplo de 2 | `MultiploDois.java` | |

Todos os 15 programas **compilam e produzem o resultado esperado** nos casos de teste (veja [Como executar e testar](#como-executar-e-testar)). O exercício 9 é o único com um `if`/`else`:

```java
int pontos = (vitorias * 3) + (empates * 1);
if (pontos >= 18) {
  System.out.println("O TIME FEZ UMA BOA CAMPANHA");
} else {
  System.out.println("O TIME DEIXOU A DESEJAR");
}
```

### Exercício da aula: a classe `Pessoa` (`resolucao/exercicio-aula-01/`)

A mesma classe foi feita em duas linguagens, o que mostra como as ideias de POO são as mesmas e a sintaxe é que muda. A `Pessoa` tem os atributos `nome`, `idade`, `peso` e `altura` e os métodos `envelhecer()`, `engordar()`, `emagrecer()` e `crescer()`. A regra de negócio está em `envelhecer()`: **quem tem menos de 21 anos cresce 0,5 cm ao fazer aniversário**.

```java
public void envelhecer() {
    if (this.idade < 21) {
        this.crescer(0.5);   // reaproveita o método crescer
    }
    this.idade++;
}
```

| Java (`Pessoa.java`) | Python (`pessoa1.py`) |
|---|---|
| atributos declarados com tipo (`String nome; int idade;`) | atributos criados no `__init__` |
| construtor com o nome da classe | construtor `__init__(self, ...)` |
| métodos dizem o que retornam (`void`) | métodos com `def` |
| `new Pessoa("João", 19, 70.0, 170.0)` | `Pessoa("João", 19, 70.0, 170.0)` |
| `this.idade++` | `self.idade += 1` |

Saída do `main` de `Pessoa.java` (João começa com 19 anos e 170,0 de altura):

```
Idade: 19 - Altura: 170.0
Idade: 20 - Altura: 170.5
Idade: 21 - Altura: 171.0
```

O programa Python repete o teste mais uma vez (aos 21 anos a altura **não** cresce mais).

## Correções aplicadas

### `resolucao/nivelamento/Cervejaria.java`

| Problema | Correção |
|---|---|
| O último comando era `System.out.printf("... R$ %.2f" + valorAPagar);`: o valor foi **concatenado ao texto** do formato em vez de ser passado como argumento. O `%.2f` ficava sem valor e o programa terminava com `MissingFormatArgumentException` depois de ler os dados, sem mostrar o total | `System.out.printf("... R$ %.2f%n", valorAPagar);` O valor agora é o argumento do `%.2f` e foi acrescentada a quebra de linha |

Os outros 14 programas e a `Pessoa` não precisaram de correção. Para ver a diferença: `diff resolucao-original/nivelamento/Cervejaria.java resolucao/nivelamento/Cervejaria.java`.

## Como executar e testar

Um programa isolado (a partir da pasta `resolucao/nivelamento`):

```bash
javac -encoding UTF-8 Cervejaria.java
java Cervejaria            # digite os números com vírgula se o Windows/Linux estiver em português
```

Todos os casos de uma vez (compila os 16 arquivos e confere trechos da saída; precisa do Python 3):

```bash
python3 testes/executar_testes.py resolucao /tmp/build-aula01 testes/casos.json
```

Resultado nesta máquina: **16 de 16 arquivos compilam e 19 de 19 casos passam**. Para comparar com a versão original, aponte o primeiro argumento para `resolucao-original`: a `Cervejaria` falha com `MissingFormatArgumentException`.

Os testes executam o Java com `-Duser.language=pt -Duser.country=BR`, ou seja, com vírgula decimal.

## Referências

- Material da aula: slides do professor Felipe de Paula Oliveira (veja `material/`).
- DEITEL, Paul; DEITEL, Harvey. *Java: como programar*. Pearson, 2016 (introdução a classes e objetos, `Scanner`, `printf`).

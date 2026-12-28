# Aula 04 — ArrayList, getters/setters e modificadores de acesso

Quarta aula da disciplina de **Programação Orientada a Objetos I**. A turma passa dos exercícios de lógica (aulas 1 a 3) para a **programação orientada a objetos de fato**: classes em pacotes, **encapsulamento** com modificadores de acesso, **getters e setters**, **herança**, **sobrescrita de método** e **polimorfismo**, guardando os objetos em uma lista (`ArrayList`).

## Contexto

| Item | Detalhe |
|---|---|
| Disciplina | Programação Orientada a Objetos I |
| Instituição | FANS — Faculdade de Nova Serrana |
| Período | 3º período, Engenharia de Software |
| Professor | Felipe de Paula Oliveira |
| Linguagem | Java (compilado e testado com o OpenJDK 21) |
| Material de origem | Resumo de estudo da aula (`.docx`, elaborado por Diego), foto da lousa com o diagrama UML de `Employee`, projeto-base de produtos fornecido em aula e o projeto de funcionários feito por Diego |

## Conteúdo desta pasta

```
aula-04-arraylist-getters-setters-modificadores/
├── README.md
├── material/                                        # originais, sem alterações
│   ├── AULA-4-resumo-de-estudo.docx                 # resumo de estudo da aula
│   ├── uml-employee-foto-da-aula.jpeg               # foto do UML projetado em aula
│   └── projeto-original-produtos/src/               # projeto-base de produtos, exatamente como veio
├── resolucao-original/
│   └── CalculoProdutos/src/                         # projeto de funcionários exatamente como foi feito em aula
├── resolucao/
│   ├── CalculoProdutos/src/                         # o mesmo projeto, com OutsourcedEmployee corrigido (110%)
│   ├── CalculoProdutos-original-corrigido/src/      # projeto-base de produtos com UMA correção (string → String)
│   ├── desafio-cadastro-veiculos/src/               # desafio do resumo: Veiculo + Program
│   └── exemplos-do-resumo/TesteLista.java           # exemplo mínimo de ArrayList
└── testes/                                          # entradas, saídas esperadas e script
```

## Conceitos

### Encapsulamento e modificadores de acesso

| Modificador | Visível em | Uso típico |
|---|---|---|
| `private` | só dentro da própria classe | atributos (os dados ficam protegidos) |
| (nenhum) *package-private* | classes do mesmo pacote | colaboração interna do pacote |
| `protected` | mesmo pacote e subclasses | membros pensados para herança |
| `public` | qualquer classe | a "interface" da classe: construtores e métodos |

### Getters e setters

O atributo fica `private` e o acesso passa por métodos. O **setter** é o lugar certo para **validar** o dado: no desafio de veículos, um preço inválido vira `0.0`.

```java
public class Veiculo {
    private String marca;
    private double preco;

    public Veiculo(String marca, double preco) {
        this.marca = marca;
        setPreco(preco);                 // o construtor também passa pela validação
    }

    public double getPreco() { return preco; }

    public void setPreco(double preco) {
        if (preco > 0) {
            this.preco = preco;
        } else {
            this.preco = 0.0;            // valor padrão em caso de erro
        }
    }
}
```

### `ArrayList`

Lista que **cresce sozinha**, diferente do array de tamanho fixo da aula 3.

```java
ArrayList<String> convidados = new ArrayList<>();
convidados.add("Alice");
convidados.add("Bob");
System.out.println(convidados.get(0));    // Alice
System.out.println(convidados.size());    // 2
```

### Herança, sobrescrita e polimorfismo

`OutsourcedEmployee` **herda** de `Employee` (relação "é um") e **sobrescreve** `payment()`. Na lista `List<Employee>` os dois tipos convivem, e o Java escolhe em tempo de execução qual `payment()` chamar: isso é **polimorfismo**.

```mermaid
classDiagram
    class Employee {
        -String name
        -Integer hours
        -Double valuePerHour
        +payment() Double
    }
    class OutsourcedEmployee {
        -Double additionalCharge
        +payment() Double
    }
    Employee <|-- OutsourcedEmployee
```

```java
List<Employee> list = new ArrayList<>();
list.add(new Employee("Ana", 8, 12.25));
list.add(new OutsourcedEmployee("João", 100, 15.00, 200.00));
for (Employee emp : list) {
    System.out.println(emp.getName() + " - $ " + String.format("%.2f", emp.payment()));
}
```

A foto `uml-employee-foto-da-aula.jpeg` mostra o diagrama usado na lousa.

## Atividades práticas

### 1. Funcionários e terceirizados (`resolucao/CalculoProdutos`)

Lê `n` funcionários; para cada um informa se é terceirizado (`y/n`), nome, horas e valor por hora (e a despesa adicional, se terceirizado) e imprime o pagamento de cada um. A classe principal é `application.Program`. Usa `Locale.setDefault(Locale.US)`, então os decimais são digitados **com ponto**.

> **Atenção ao separador decimal.** Este programa chama `Locale.setDefault(Locale.US)` (é a forma usada no exercício original), então os números decimais são digitados **com ponto**, mesmo em um Windows em português: digite `20.50`, e não `20,50` (com vírgula acontece `InputMismatchException`). A saída também sai com ponto (`$ 205.00`). Já o desafio de veículos, mais abaixo, **não** altera a localidade e pede **vírgula** (`25000,5`).

Execução de exemplo (entrada de `testes/entrada-funcionarios.txt`):

```
Enter the number of employees: 3
Employee #1 data:
Outsourced (y/n)? n
Name: Maria Silva
Hours: 10
Value per hour: 20.50
...
PAYMENTS:
Maria Silva - $ 205.00
João Souza - $ 1720.00
Ana - $ 98.00
```

A pasta traz também as classes `Product`, `UsedProduct` e `ImportedProduct`, que são as do projeto-base de produtos (veja o item seguinte) e não são usadas pelo `Program` de funcionários. Nesta cópia o `ImportedProduct` já está com `String`, ou seja, já traz a correção descrita em [Correções aplicadas](#correções-aplicadas).

### 2. Etiquetas de preço de produtos (`resolucao/CalculoProdutos-original-corrigido`)

Projeto-base de produtos fornecido em aula: produto comum (`c`), usado (`u`, com data de fabricação) e importado (`i`, com taxa alfandegária). Cada classe sobrescreve `priceTag()`.

```
PRICE TAGS:
Lápis $ 2.50
Notebook (used) $ 1200.00 (Manufacture date: 15/03/2020)
Tablet $ 850.00 (Customs fee: $ 50.00)
```

### 3. Desafio: cadastro de veículos (`resolucao/desafio-cadastro-veiculos`)

Código extraído do resumo de estudo (cabeçalho de cada arquivo indica a origem). Mostra o setter validando o preço. Os decimais são digitados **com vírgula** (o programa não altera o `Locale`).

```
--- RELATÓRIO DE VEÍCULOS ---
Marca: Fiat Uno | Valor: R$ 25000,50
Marca: Volvo | Valor: R$ 0,00        <- preço informado inválido, o setter gravou 0.0
```

## Correções aplicadas

| Onde | O que foi alterado |
|---|---|
| `resolucao/CalculoProdutos-original-corrigido/.../ImportedProduct.java` | O construtor declarava `string name` (minúsculo), tipo que **não existe** em Java, e o projeto-base não compila. Foi trocado por `String`, com um comentário `// CORREÇÃO`. A cópia **sem** alteração está em `material/projeto-original-produtos/` |
| `resolucao/CalculoProdutos/.../OutsourcedEmployee.java` | O pagamento do terceirizado era `super.payment() + additionalCharge`, ou seja, somava só 100% da despesa adicional, embora o comentário do código falasse em 110%. Passou a ser `super.payment() + 1.1 * additionalCharge` (pagamento base mais **110%** da despesa adicional, como na versão clássica do exercício). Efeito no exemplo: João Souza (100 h × 15,00 + 200,00 de despesa) passa de `$ 1700.00` para `$ 1720.00`. A versão original está em `resolucao-original/CalculoProdutos/` |
| Arquivos extraídos do resumo (`desafio-cadastro-veiculos`, `TesteLista`) | Só foram ajustadas as linhas de `import` (no resumo ficam agrupadas num bloco; aqui cada arquivo importa só o que usa). Há um cabeçalho informando isso |

## Pontos de atenção

| Ponto | Observação |
|---|---|
| Separador decimal | Os programas de funcionários e de produtos usam ponto (`Locale.US`); o de veículos usa a configuração da máquina, ou seja, **vírgula** em português do Brasil. É uma inconsistência da própria aula; foi mantida para não alterar o comportamento esperado pelo exercício, e está documentada aqui. Se quiser vírgula nos dois primeiros, basta remover a linha `Locale.setDefault(Locale.US);` e digitar `20,50` |
| Entrada | Nenhum programa valida texto digitado no lugar de número |

## Como executar e testar

Compilar e rodar um projeto (exemplo: funcionários), a partir da pasta `resolucao/CalculoProdutos/src`:

```bash
javac -encoding UTF-8 -d ../out application/Program.java entities/*.java
java -cp ../out application.Program
```

Todos os testes (precisa do JDK 17 ou superior e do `bash`):

```bash
bash testes/executar-testes.sh
```

Resultado nesta máquina: **3 de 3 programas compilam e produzem a saída esperada** (funcionários, produtos e veículos). O resumo de estudo também traz outros trechos de código; os que formam programas completos estão em `resolucao/`, e os demais trechos permanecem apenas no documento em `material/`.

## Referências

- Resumo de estudo da aula e foto do UML (veja `material/`).
- DEITEL, Paul; DEITEL, Harvey. *Java: como programar*. Pearson, 2016 (classes e objetos, `ArrayList`, herança e polimorfismo).

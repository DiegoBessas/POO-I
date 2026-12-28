# Aula 06 — Interfaces, composição e agregação, modelagem com UML

Sexta aula da disciplina de **Programação Orientada a Objetos I**. É uma aula **teórica**: apresenta as **interfaces** em Java (e como elas se diferenciam das classes abstratas da aula 5), a diferença entre **composição** e **agregação** e a **modelagem de sistemas com UML**, em especial o **diagrama de classes**. Esta pasta reúne o material da aula; **não há código a executar**, e por isso não existem as pastas `resolucao/` e `testes/`.

## Contexto

| Item | Detalhe |
|---|---|
| Disciplina | Programação Orientada a Objetos I |
| Instituição | FANS — Faculdade de Nova Serrana |
| Período | 3º período, Engenharia de Software |
| Professor | Felipe de Paula Oliveira |
| Tipo da aula | Teórica (sem exercícios de código nesta pasta) |
| Material de origem | Dois PDFs de aula (composição x agregação; modelagem com UML) e dois resumos de estudo em `.docx` (elaborados por Diego) |

## Conteúdo desta pasta

```
aula-06-interfaces-composicao-agregacao-uml/
├── README.md
└── material/                                                 # originais, sem alterações
    ├── composicao-x-agregacao.pdf                            # tabela comparativa composição x agregação
    ├── modelagem-de-sistemas-com-uml.pdf                     # guia de diagramas de classes
    ├── interfaces-composicao-agregacao-modelagem-oo-resumo.docx   # resumo de estudo da aula
    └── diagrama-de-classes-uml-resumo.docx                   # resumo de estudo sobre diagrama de classes UML
```

Os dois `.docx` são **resumos de estudo elaborados por Diego** e não foram alterados. Os exemplos de código abaixo são curtos, escritos para este README com base no conteúdo da aula, e servem de ilustração.

## Conceitos

### 1. Interface

Uma **interface** é um **contrato**: lista o que a classe deve saber fazer, sem dizer como. A classe "assina" o contrato com `implements` e, se não implementar todos os métodos, o código **não compila**.

```java
public interface Pagavel {
    double calcularPagamento();          // implicitamente public abstract
}

public class Funcionario implements Pagavel {
    @Override
    public double calcularPagamento() { return 1500.0; }
}
```

Desde o Java 8 as interfaces também podem ter métodos `default` (com corpo) e `static`. Uma classe pode `implements` **várias** interfaces, mas só pode `extends` **uma** classe.

| | Classe abstrata (aula 5) | Interface |
|---|---|---|
| Palavra-chave | `abstract class` / `extends` | `interface` / `implements` |
| Estado (atributos de instância) | pode ter | não tem (só constantes) |
| Métodos com corpo | pode ter | só `default` e `static` |
| Quantas uma classe pode usar | uma | várias |
| Ideia | "é um" (família de classes) | "sabe fazer" (capacidade) |

### 2. Composição x agregação

Ambas são associações do tipo **parte-todo** ("tem um"); a diferença está no **ciclo de vida** da parte.

| Característica | Composição | Agregação |
|---|---|---|
| Relação | parte-todo **forte** | parte-todo **fraca** |
| Ciclo de vida | a parte **depende** do todo: destruído o todo, a parte também é | a parte **existe independentemente** do todo |
| Exemplo | um coração pertence a um corpo | um aluno pertence a uma turma, mas continua existindo se a turma acabar |
| UML | losango **preenchido** (preto) | losango **vazio** (branco) |
| Implementação | a parte é geralmente **criada dentro** da classe que a contém | a parte é **recebida de fora** (passada ao construtor ou a um método) |

```java
// Composição: o Coracao nasce dentro do Corpo e não existe sem ele
public class Corpo {
    private final Coracao coracao = new Coracao();
}

// Agregação: o Aluno existe antes e depois da Turma; ela só o referencia
public class Turma {
    private final List<Aluno> alunos = new ArrayList<>();
    public void matricular(Aluno aluno) { alunos.add(aluno); }
}
```

### 3. UML e diagrama de classes

A **UML** (*Unified Modeling Language*) é a linguagem padrão para visualizar e documentar sistemas orientados a objetos. O **diagrama de classes** mostra a estrutura estática: classes, atributos, métodos e relacionamentos. Cada classe é um retângulo em três compartimentos (nome, atributos, métodos), com a **visibilidade** de cada membro:

| Símbolo | Visibilidade | Em Java |
|---|---|---|
| `+` | pública | `public` |
| `-` | privada | `private` |
| `#` | protegida | `protected` |

Relacionamentos vistos no material: **associação**, **agregação** (losango vazio), **composição** (losango cheio), **generalização/herança**, **dependência** (seta tracejada) e a implementação de interfaces, além de **multiplicidade** (cardinalidade), classes abstratas (nome em itálico) e interfaces (estereótipo `«interface»`). Os detalhes e as notações exatas estão nos dois resumos em `material/`.

```mermaid
classDiagram
    class Pagavel {
        <<interface>>
        +calcularPagamento() double
    }
    class Funcionario {
        -String nome
        +calcularPagamento() double
    }
    class Corpo
    class Coracao
    class Turma
    class Aluno
    Pagavel <|.. Funcionario
    Corpo *-- Coracao : composição
    Turma o-- Aluno : agregação
```

O diagrama acima (renderizado automaticamente pelo GitHub) é um exemplo próprio, feito a partir dos conceitos desta aula.

## Para praticar

Sugestões de estudo (não fazem parte do material do professor):

1. Transformar a classe abstrata `Funcionario` da aula 5 em uma interface `Pagavel` e comparar as duas versões.
2. Desenhar o diagrama de classes do projeto de mídias da aula 5 (`Media`, `Cd`, `Dvd`) indicando a visibilidade de cada membro.
3. Decidir, para "Pedido e Itens", "Biblioteca e Livros" e "Carro e Motor", se a relação é composição ou agregação e justificar pelo ciclo de vida.

As aulas 7 a 9 usam estes conceitos na prática (interfaces gráficas, design orientado a objetos e acesso a banco de dados).

## Referências

- PDFs e resumos de estudo da aula (veja `material/`).
- DEITEL, Paul; DEITEL, Harvey. *Java: como programar*. Pearson, 2016 (interfaces e polimorfismo).

# Aula 05 — Revisão: Garbage Collector, TAD, classe abstrata e `@Override`

Quinta aula da disciplina de **Programação Orientada a Objetos I**. Retoma e aprofunda a orientação a objetos: **construtores**, **gerenciamento de memória e Garbage Collector**, **instanciação**, **Tipo Abstrato de Dados (TAD)**, **classes abstratas**, **encapsulamento**, **polimorfismo** e a anotação **`@Override`**. A parte prática reaproveita o projeto de funcionários da aula 4 e acrescenta uma hierarquia de **mídias** (CD e DVD).

## Contexto

| Item | Detalhe |
|---|---|
| Disciplina | Programação Orientada a Objetos I |
| Instituição | FANS — Faculdade de Nova Serrana |
| Período | 3º período, Engenharia de Software |
| Professor | Felipe de Paula Oliveira |
| Linguagem | Java (compilado e testado com o OpenJDK 21) |
| Material de origem | PDF *Revisão de conteúdo* do professor, resumo de estudo da aula e documento sobre `@Override` (`.docx`, elaborados por Diego), foto do UML de mídias e o projeto `CalculoProdutos_2` feito por Diego |

## Conteúdo desta pasta

```
aula-05-revisao-gc-tad-classe-abstrata/
├── README.md
├── material/                                        # originais, sem alterações
│   ├── revisao-de-conteudo-poo.pdf                  # PDF do professor: construtores, GC, abstrata, encapsulamento, polimorfismo
│   ├── AULA-5-resumo-de-estudo.docx                 # resumo de estudo da aula
│   ├── A-Anotacao-Override.docx                     # documento sobre @Override
│   └── uml-midia-cd-dvd.jpeg                        # UML de Midia, Cd e DVD
├── resolucao-original/
│   └── CalculoProdutos_2/src/                       # projeto exatamente como foi feito em aula
├── resolucao/
│   ├── CalculoProdutos_2/src/                       # o mesmo projeto, com OutsourcedEmployee corrigido (110%)
│   └── exemplos-do-resumo/                          # 4 programas completos extraídos do resumo
│       ├── gerenciador-de-memoria/
│       ├── tad-carrinho-de-compras/
│       ├── polimorfismo-classe-abstrata/
│       └── sistema-corporativo-final/
└── testes/                                          # entradas, saídas esperadas e script
```

## Conceitos

### Construtores

Métodos especiais que **inicializam** o objeto: têm o **mesmo nome da classe**, **não têm tipo de retorno**, podem ter parâmetros, e toda classe tem um (se você não escrever nenhum, o Java cria o padrão, sem parâmetros).

### Stack, Heap e Garbage Collector

Variáveis locais e referências ficam na **Stack**; os objetos criados com `new` ficam no **Heap**. Quando nenhuma referência aponta mais para um objeto, ele fica **elegível** ao **Garbage Collector (GC)**, que libera a memória sozinho, sem o programador desalocar (diferente de C/C++). O GC atua na JVM e não é controlado diretamente: `System.gc()` é só um **pedido**, que a JVM pode ignorar.

```java
Relatorio rel1 = new Relatorio("Vendas Anuais");
Relatorio rel2 = new Relatorio("Balanço Financeiro");
rel2 = null;                              // o objeto "Balanço Financeiro" perde a referência: vira lixo
rel1 = new Relatorio("Novo Vendas Anuais"); // o objeto "Vendas Anuais" também vira lixo
System.gc();                              // sugere a coleta
```

O exemplo do resumo (`GerenciadorDeMemoria`) usa o método `finalize()` para mostrar a coleta. Esse método está **marcado como obsoleto (deprecated for removal)** nas versões atuais do Java; serve só para fins didáticos. Como a hora da coleta não é garantida, **a saída desse programa pode variar** entre execuções, e por isso ele **não está nos testes automáticos** (compila, mas não tem saída esperada fixa).

### Tipo Abstrato de Dados (TAD)

Um TAD separa o **"o quê"** (a interface pública) do **"como"** (a implementação escondida). O cliente usa só os métodos públicos; a lista interna é `private`.

```java
static class CarrinhoDeCompras {
    private List<String> itens = new ArrayList<>();   // implementação oculta

    public void adicionarItem(String item) { ... }    // interface pública
    public int getTotalDeItens() { return itens.size(); }   // não devolve a lista: protege os dados
}
```

Saída do exemplo `tad-carrinho-de-compras`:

```
Item 'Notebook' adicionado com sucesso.
Item 'Mousepad' adicionado com sucesso.
Total no carrinho: 2
```

### Classe abstrata

Classe que **não pode ser instanciada** e que declara métodos `abstract` (sem corpo), obrigando cada subclasse concreta a implementá-los: é um **contrato**. Se a subclasse esquece o método, o código **não compila**.

```java
abstract static class Funcionario {
    public abstract double calcularPagamentoTotal();   // sem corpo: as filhas é que definem
}

static class Desenvolvedor extends Funcionario {
    @Override
    public double calcularPagamentoTotal() { return getSalarioBase() * 1.30; }   // base + 30%
}
```

```mermaid
classDiagram
    class Funcionario {
        <<abstract>>
        -String nome
        -double salarioBase
        +calcularPagamentoTotal()* double
    }
    class Desenvolvedor {
        -String linguagem
        +calcularPagamentoTotal() double
    }
    class Gerente {
        -double bonusAnualFixado
        +calcularPagamentoTotal() double
    }
    Funcionario <|-- Desenvolvedor
    Funcionario <|-- Gerente
```

Saídas dos exemplos `polimorfismo-classe-abstrata` e `sistema-corporativo-final` (as mesmas variáveis do tipo genérico chamam o cálculo específico de cada subclasse):

```
Salário de Alice: R$ 5200.0          <- Desenvolvedor: 4000 + 30%
Salário de Bob: R$ 13000.0           <- Gerente: 8000 + bônus fixo de 5000

=== TABELA DE PREÇOS FINAIS ===
Produto Cód: 101 | Preço de Venda: R$ 1180.0     <- ProdutoNacional (custo + ICMS)
Produto Cód: 202 | Preço de Venda: R$ 1300.0     <- ProdutoImportado (custo + taxa de importação)
```

### `@Override`

Anotação que diz ao compilador: "este método **sobrescreve** o da superclasse". Se o nome ou os parâmetros não baterem com o da classe mãe, o **compilador avisa o erro**, em vez de criar um método novo sem querer. Há um documento específico sobre o tema em `material/A-Anotacao-Override.docx`.

## Atividades práticas (`resolucao/CalculoProdutos_2`)

Projeto feito em aula (código e mensagens em inglês). Contém:

| Programa | O que faz |
|---|---|
| `application.Program_Employee` | O mesmo exercício de funcionários e terceirizados da aula 4 (`Employee` e `OutsourcedEmployee`); só os comentários diferem da versão anterior |
| `application.Program_Media` | Cadastra mídias do tipo CD (artista e número de faixas) ou DVD (diretor) e imprime um relatório com `printInfo()` polimórfico |
| `entities.*` | `Media`, `Cd`, `Dvd`, `Employee`, `OutsourcedEmployee`, `Product`, `UsedProduct`, `ImportedProduct` |

```mermaid
classDiagram
    class Media {
        -String title
        -int totalTime
        -boolean available
        -String comment
        +printInfo()
    }
    class Cd {
        -String artist
        -int numberOfTracks
        +printInfo()
    }
    class Dvd {
        -String director
        +printInfo()
    }
    Media <|-- Cd
    Media <|-- Dvd
```

> **Atenção ao separador decimal.** Os programas desta aula chamam `Locale.setDefault(Locale.US)` (é a forma usada no exercício original), então os números decimais são digitados **com ponto**, mesmo em um Windows em português: digite `20.50`, e não `20,50` (com vírgula acontece `InputMismatchException`). A saída também sai com ponto (`$ 205.00`).

Relatório de exemplo (entrada de `testes/entrada-midias.txt`): `Cd` e `Dvd` chamam `super.printInfo()` e acrescentam os próprios campos.

```
MEDIA REPORT:
Title: Abbey Road
Total Time: 47 min
Available: Yes
Comment: clássico
Artist: The Beatles
Number of Tracks: 17
-------------------------
Title: Matrix
Total Time: 136 min
Available: No
Comment: ficção
Director: Wachowski
-------------------------
```

## Correções aplicadas

| Onde | O que foi alterado |
|---|---|
| `resolucao/CalculoProdutos_2/.../OutsourcedEmployee.java` | Mesma correção da aula 4: o pagamento somava só 100% da despesa adicional (`super.payment() + additionalCharge`), apesar de o comentário falar em 110%. Passou a ser `super.payment() + 1.1 * additionalCharge`. João Souza (100 h × 15,00 + 200,00) passa de `$ 1700.00` para `$ 1720.00`. A versão original está em `resolucao-original/CalculoProdutos_2/` |
| Arquivos extraídos do resumo | Só foram ajustadas, quando necessário, as linhas de `import`; cada arquivo traz um cabeçalho com a origem |

## Pontos de atenção

| Ponto | Observação |
|---|---|
| `Media` | No projeto da aula a classe `Media` é **concreta** (pode ser instanciada). Seria possível declará-la `abstract` (o tema da aula), mas o código foi mantido como feito |
| Separador decimal | `Program_Employee` e `Program_Media` chamam `Locale.setDefault(Locale.US)`: os decimais são digitados **com ponto** (`15.00`), mesmo em um Windows em português, e a saída também sai com ponto. Digitar vírgula causa `InputMismatchException`. Mantido como no exercício original; para usar vírgula, remova a linha `Locale.setDefault(Locale.US);` |
| `GerenciadorDeMemoria` | Usa `finalize()` (obsoleto) e tem saída não determinística, como explicado acima. Ao compilar, o `javac` pode emitir um aviso de API obsoleta |

## Como executar e testar

Compilar e rodar um dos programas, a partir de `resolucao/CalculoProdutos_2/src`:

```bash
javac -encoding UTF-8 -d ../out application/Program_Media.java entities/*.java
java -cp ../out application.Program_Media
```

Um exemplo do resumo (por exemplo, o TAD):

```bash
cd resolucao/exemplos-do-resumo/tad-carrinho-de-compras
javac -encoding UTF-8 TipoAbstratoDados.java
java TipoAbstratoDados
```

Todos os testes (precisa do JDK 17 ou superior e do `bash`):

```bash
bash testes/executar-testes.sh
```

Resultado nesta máquina: **2 de 2 programas** (funcionários e mídias) produzem a saída esperada. Os três exemplos determinísticos do resumo (TAD, polimorfismo abstrato e sistema corporativo) foram compilados e executados e dão as saídas mostradas acima.

## Referências

- PDF *Revisão de conteúdo* do professor, resumo de estudo e documento sobre `@Override` (veja `material/`).
- DEITEL, Paul; DEITEL, Harvey. *Java: como programar*. Pearson, 2016 (herança, polimorfismo, classes e métodos abstratos).

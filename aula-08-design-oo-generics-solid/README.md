# Aula 08 — Design orientado a objetos, generics e SOLID

Oitava aula da disciplina de **Programação Orientada a Objetos I**. Reúne os assuntos de **design orientado a objetos** vistos até aqui: o problema da **classe base frágil** (*fragile base class*), **herança x composição**, **polimorfismo paramétrico (generics) x polimorfismo por subtipagem**, **agregação x composição**, o padrão **MVC**, e os princípios **SOLID** (em especial SRP e OCP). A parte prática tem três blocos: a lista *Mão na Massa 5*, a **Lista de Exercícios de POO I** (5 questões teóricas e 7 práticas) e a **Parte II da avaliação (Nota 2)**.

## Contexto

| Item | Detalhe |
|---|---|
| Disciplina | Programação Orientada a Objetos I |
| Instituição | FANS — Faculdade de Nova Serrana |
| Período | 3º período, Engenharia de Software |
| Professor | Felipe de Paula Oliveira |
| Linguagem | Java (compilado e testado com o OpenJDK 21) |
| Material de origem | Enunciados em PDF (Mão na Massa 5, Lista de Exercícios, Parte II da avaliação), documentos de **resolução de referência** (`.docx`) da lista e da Parte II e o resumo de estudo da aula (os três `.docx` foram elaborados por Diego) |

## Conteúdo desta pasta

```
aula-08-design-oo-generics-solid/
├── README.md
├── material/                                              # originais, sem alterações
│   ├── mao-na-massa-5-enunciado.pdf
│   ├── lista-de-exercicios-poo-i-em-java.pdf
│   ├── lista-de-exercicios-resolucao-de-referencia.docx
│   ├── parte-ii-avaliativo-nota-2-enunciado.pdf
│   ├── parte-ii-avaliativo-resolucao-de-referencia.docx
│   └── AULA-8-resumo-de-estudo.docx
├── resolucao/
│   ├── mao-na-massa-5/                                    # 4 programas (código de Diego)
│   │   ├── 1-funcionarios-departamento/
│   │   ├── 2-pedido-itens-produto/
│   │   ├── 3-relogio-despertador/
│   │   └── 4-automovel-motor-pneus/
│   ├── lista/                                             # código extraído da resolução de referência
│   │   ├── teoria/ (q01 a q04)
│   │   ├── q05-mvc/
│   │   ├── q06-q07-funcionarios-polimorfismo/
│   │   ├── q08-carro-motor/
│   │   ├── q09-departamento-professor/
│   │   ├── q10-tela-simples/
│   │   ├── q11-biblioteca/
│   │   └── q12-cadastro-aluno/
│   └── parte-ii-avaliativo/                               # código extraído da resolução de referência
│       ├── q1-ingressos/  q2-imoveis/  q3-pessoas/
│       ├── q4-testadora/                                  # Testadora.java + ENUNCIADO-RECONSTRUIDO.md
│       └── parte-ii-avaliativo-resolucao-de-referencia-corrigida.docx   # cópia com a "Saída esperada" corrigida
└── testes/                                                # scripts e saídas esperadas
```

### De onde vem cada código

| Pasta | Origem |
|---|---|
| `resolucao/mao-na-massa-5/` | Programas escritos por Diego, **sem alterações** |
| `resolucao/lista/` | Trechos de código do documento *lista-de-exercicios-resolucao-de-referencia.docx*. Cada arquivo traz um **cabeçalho dizendo a origem**. Só as linhas de `import` foram ajustadas, para que cada arquivo compile sozinho |
| `resolucao/parte-ii-avaliativo/` | Idem, a partir de *parte-ii-avaliativo-resolucao-de-referencia.docx* |

Ou seja: são códigos de **referência de estudo** (documentos elaborados por Diego), compilados e executados aqui, e não foram reescritos.

## Conceitos

### Problema da classe base frágil (Q1)

Quando uma subclasse depende de **como** a superclasse funciona por dentro, uma mudança "inofensiva" na superclasse quebra a subclasse. No exemplo, `ContaEspecial` sobrescreve o método interno `registrarTransacao()` para cobrar uma taxa de 1%; isso só funciona enquanto `Conta.depositar()` chamar esse método. Se a superclasse deixar de chamá-lo (ou passar a chamá-lo de outro modo), a taxa some ou se repete, sem que a subclasse tenha sido tocada. A mitigação principal é **trocar herança por composição**: `ContaSegura` *possui* uma `Conta`, delega o depósito a ela e aplica a taxa por conta própria, sem depender de detalhes internos. O material também compara acoplamento (a herança acopla mais) e coesão.

### Generics x subtipagem (Q2)

| | Polimorfismo por subtipagem | Polimorfismo paramétrico (generics) |
|---|---|---|
| Mecanismo | herança e interfaces (`Forma` → `Circulo`, `Retangulo`) | parâmetro de tipo (`Par<A, B>`) |
| Quando usar | o comportamento **varia** conforme o subtipo | o comportamento é **o mesmo** para qualquer tipo (listas, pares, pilhas) |
| Segurança de tipo | verificada em hierarquia | o compilador verifica, sem *casts* e sem `ClassCastException` |

```java
Par<String, Integer> nomeIdade = new Par<>("Diego", 20);
String nome = nomeIdade.getPrimeiro();      // o compilador já sabe que é String
```

### Composição, estratégia, SRP e OCP (Q3)

"Favoreça a composição sobre a herança": em `Funcionario`, o cálculo de bônus fica em objetos **estratégia** (`BonusPorAntiguidade`, `BonusPorDesempenho`), que implementam `EstrategiaBonus`. Cada classe tem **uma responsabilidade** (SRP) e novas regras entram **criando classes novas**, sem editar as existentes (OCP).

```mermaid
classDiagram
    class EstrategiaBonus {
        <<interface>>
        +calcular(double salario) double
    }
    class Funcionario {
        -EstrategiaBonus estrategia
    }
    class BonusPorAntiguidade
    class BonusPorDesempenho
    EstrategiaBonus <|.. BonusPorAntiguidade
    EstrategiaBonus <|.. BonusPorDesempenho
    Funcionario o-- EstrategiaBonus
```

### Agregação x composição (Q4, Q8, Q9, Q11)

A pergunta é sempre: *a parte sobrevive sem o todo?* `Motor` não existe sem `Carro` (composição, Q8); `Professor` existe sem `Departamento` (agregação, Q9); na biblioteca, `Autor` se agrega a `Livro` e a `Biblioteca` é composta pelos itens do acervo (Q11).

### MVC (Q5)

Separa **Model** (dados e regras), **View** (a janela Swing) e **Controller** (trata os eventos e liga os dois). Melhora a testabilidade, porque o modelo pode ser testado sem abrir janela.

## Atividades práticas

### Mão na Massa 5 (`resolucao/mao-na-massa-5`)

| # | Enunciado (resumo) | Pasta | Saída de exemplo |
|---|---|---|---|
| 1 | Funcionários e departamentos, com associação entre duas classes | `1-funcionarios-departamento` | `Funcionario{ nome='Diego Silva', cargo='Desenvolvedor Java', salario=R$6500,00, Departamento{ ... } }`, depois reajuste de 10% (R$ 7150,00) e transferência de departamento |
| 2 | Pedido composto por itens, cada item ligado a um produto; total pela soma | `2-pedido-itens-produto` | 5 canetas + 2 cadernos + 1 mochila → `TOTAL DO PEDIDO: R$ 227,29` |
| 3 | `Despertador` com horário atual e de despertar, que avança 1 segundo | `3-relogio-despertador` | `14:30:03  ** ALARME ***` ao atingir o horário programado |
| 4 | Automóvel com motor e 4 pneus, `toString()` em cada classe | `4-automovel-motor-pneus` | `AUTOMÓVEL: Toyota Corolla`, motor de 128 hp, pneus Michelin e Bridgestone, abastecimento de 20 L (50 → 70 L) |

### Lista de Exercícios de POO I (`resolucao/lista`)

| Questão | Tema | Pasta |
|---|---|---|
| 1 | Fragile base class; herança x composição | `teoria/q01-fragile-base-class` |
| 2 | Generics x subtipagem | `teoria/q02-polimorfismo-parametrico-x-subtipagem` |
| 3 | Composição, SRP e OCP | `teoria/q03-composicao-estrategia-bonus` |
| 4 | Agregação x composição | `teoria/q04-agregacao-x-composicao` |
| 5 | MVC com Swing | `q05-mvc` |
| 6 e 7 | `Funcionario`, `Gerente` (bônus 20%), `Desenvolvedor` (bônus 10%) e lista polimórfica | `q06-q07-funcionarios-polimorfismo` |
| 8 | `Carro` possui `Motor` (composição) e delega `ligar()` | `q08-carro-motor` |
| 9 | `Departamento` com vários `Professor` (agregação), adicionar e remover | `q09-departamento-professor` |
| 10 | Tela com campo, botão e label | `q10-tela-simples` |
| 11 | Biblioteca: `ItemBiblioteca` abstrata, `Livro`, `Revista`, `Autor`, empréstimo | `q11-biblioteca` |
| 12 | Tela de cadastro de aluno (`JFrame`) | `q12-cadastro-aluno` |

Saída das questões 6 e 7:

```
=== Relatório de Bônus ===

Ana Beatriz [Gerente] | Salário: R$8000,00 | Bônus: R$1600,00
Diego Souza [Desenvolvedor] | Salário: R$5000,00 | Bônus: R$500,00
...
=== Total de Bônus a Pagar: R$5100,00 ===
```

### Parte II da avaliação — Nota 2 (`resolucao/parte-ii-avaliativo`)

| # | Enunciado (resumo) | Pasta |
|---|---|---|
| 1 | `Ingresso` (valor e `imprimeValor()`), `VIP` (adicional), `Normal`, `CamaroteInferior` (com localização) e `CamaroteSuperior`, mais cara, que herda de `VIP` | `q1-ingressos` |
| 2 | `Imovel` (endereço e preço), `Novo` (adicional no preço) e `Velho` (desconto no preço) | `q2-imoveis` |
| 3 | Diagrama `Pessoa` → `Rica` (`fazCompras()`), `Pobre` (`trabalha()`), `Miseravel` (`mendiga()`) | `q3-pessoas` |
| 4 | Classe `Testadora` com `main` para todos os projetos | `q4-testadora` |

Exemplo da saída da `Testadora`:

```
Ingresso VIP | Valor base: R$150,00 | Adicional: R$80,00 | Total: R$230,00
Camarote Superior | Valor base: R$200,00 | Adicional VIP: R$100,00 | Adicional Superior: R$200,00 | Total: R$500,00
[IMÓVEL NOVO] Rua das Flores, 100 - Nova Serrana/MG | Preço base: R$350000,00 | Adicional: R$50000,00 | Preço final: R$400000,00
Antônio dos Anjos está pedindo ajuda nas ruas.
```

## Correções e observações

Nesta aula **nenhum código foi alterado** além dos `import`s. Houve duas correções de **documentação** (tabela abaixo), feitas em cópias, sem mexer nos originais de `material/`, e algumas observações:

### Correções de documentação

| O quê | Como ficou |
|---|---|
| **Item 4 da Parte II** (o PDF do enunciado termina no meio da frase *"Neste método:"*, e a página 2 está praticamente em branco) | O PDF original não foi alterado. Foi escrita uma **reconstrução por dedução**, a partir do que a `Testadora` de referência faz: [`resolucao/parte-ii-avaliativo/q4-testadora/ENUNCIADO-RECONSTRUIDO.md`](resolucao/parte-ii-avaliativo/q4-testadora/ENUNCIADO-RECONSTRUIDO.md). O arquivo diz, logo no início, que **não é texto do professor** |
| **"Saída esperada"** da resolução de referência da Parte II (diferia da saída real em 3 pontos: `R$350.000,00` com separador de milhar, mas `%.2f` imprime `R$350000,00`; o trecho ` - Nova Serrana/MG` do endereço estava ausente; `R$85.000,00` no Projeto 3, mas o código imprime `R$85000,00`) | O `.docx` original continua em `material/`. Em `resolucao/parte-ii-avaliativo/` há a cópia [`parte-ii-avaliativo-resolucao-de-referencia-corrigida.docx`](resolucao/parte-ii-avaliativo/parte-ii-avaliativo-resolucao-de-referencia-corrigida.docx), igual ao original, exceto pela saída esperada, que agora reproduz a saída real do código (a mesma de `testes/saida-esperada-parte-ii-testadora.txt`), com uma nota no título da seção |

### Observações (sem alteração)

| Onde | Observação |
|---|---|
| Mão na Massa 5, nº 2 (`Pedido`) | O atributo `valor_total` é atualizado a cada item, mas **nunca é lido** (o total é recalculado em `obter_total()`), e usa `float`. Funciona, mas é um cache sem uso |
| Lista, Q8 (`Motor`) | O construtor *package-private* do `Motor` não restringe nada quando todas as classes estão no pacote padrão. Para realmente impedir `new Motor()` fora de `Carro` seria preciso colocar as classes em pacotes diferentes ou usar uma classe aninhada |
| Lista, Q12 (`CadastroAluno`) | A validação da data de nascimento confere só o **formato** `dd/mm/aaaa`, então aceita `99/99/9999` |

## Como executar e testar

Um programa de console, por exemplo a `Testadora`, a partir de `resolucao/parte-ii-avaliativo`:

```bash
javac -encoding UTF-8 -d ../../out $(find . -name '*.java')
java -cp ../../out Testadora
```

Todos os programas de console e as verificações de compilação (JDK 17 ou superior e `bash`):

```bash
bash testes/executar-testes.sh
```

As telas Swing (Q5, Q10 e Q12) são testadas à parte, apertando os botões por código (precisa de ambiente gráfico; em Linux sem monitor usa o `xvfb-run`):

```bash
bash testes/executar-testes-swing.sh
```

Resultado nesta máquina: **16 de 16 verificações do script de console** (9 programas com saída conferida e 7 verificações de compilação) e **9 de 9 verificações das telas Swing**. Os decimais saem com vírgula porque os testes rodam com localidade `pt-BR`.

## Referências

- Enunciados, resoluções de referência e resumo de estudo (veja `material/`).
- DEITEL, Paul; DEITEL, Harvey. *Java: como programar*. Pearson, 2016 (herança, polimorfismo, interfaces e GUI com Swing).
- MARTIN, Robert C. Princípios SOLID, conforme apresentados no resumo da aula.

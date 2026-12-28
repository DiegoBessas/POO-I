# Programação Orientada a Objetos I

Atividades, exercícios, projetos e material de estudo da disciplina de **Programação Orientada a Objetos I (POO I)** do curso de **Engenharia de Software** da **FANS — Faculdade de Nova Serrana** (Nova Serrana, MG). O conteúdo de cada aula fica em uma pasta própria, com o material original (slides, enunciados e resumos de estudo), o código em **Java**, testes automáticos e um README que explica o contexto, os conceitos e como executar. Segue o mesmo padrão de organização dos repositórios de Banco de Dados I e II.

## Sobre a disciplina

Disciplina cursada no **3º período**, com o professor **Felipe de Paula Oliveira**. Começa com um nivelamento de lógica em Java (entrada e saída, decisão e repetição) e chega ao paradigma orientado a objetos de fato: classes, objetos, `ArrayList`, getters e setters, modificadores de acesso, herança, polimorfismo, classes abstratas, interfaces, composição e agregação, modelagem em **UML**, interfaces gráficas com **Swing**, princípios **SOLID**, padrões **GRASP** e **GoF**, e uma introdução a **JDBC** (gravar dados de uma tela Swing em um banco MySQL).

A referência principal citada ao longo dos READMEs é DEITEL, Paul; DEITEL, Harvey. *Java: como programar*. Pearson, 2016 (o livro **não** está neste repositório; veja [Arquivos que não foram incluídos](#arquivos-que-não-foram-incluídos)).

## Aulas

| Aula | Tema | Conteúdo |
|---|---|---|
| [01](aula-01-introducao-e-nivelamento/) | Introdução e nivelamento em Java | Apresentação da disciplina (ementa e objetivos), conceitos básicos de POO, lista de **15 exercícios de nivelamento** (entrada com `Scanner`, cálculos, condicional simples) e a classe `Pessoa` (Java e Python) |
| [02](aula-02-estruturas-de-decisao/) | Estruturas de decisão | Revisão de `if`/`else`/`switch` e lista de **17 exercícios** (média, bônus, empréstimo, triângulo, plano de saúde, estacionamento, forma de pagamento...) |
| [03](aula-03-estruturas-de-repeticao/) | Estruturas de repetição | Revisão de arrays, `while` e `for` e lista de **15 exercícios** (tabuada, somas, contagens, sentinela); **10 arquivos corrigidos** (7 não compilavam; 3 com faixas e mensagem erradas) |
| [04](aula-04-arraylist-getters-setters-modificadores/) | `ArrayList`, getters, setters e modificadores de acesso | Projeto `CalculoProdutos` (herança `Employee`/`OutsourcedEmployee`, polimorfismo com lista), UML do exercício, desafio *Cadastro de Veículos* e projeto-base dos produtos (com correção); `OutsourcedEmployee` corrigido para pagar 110% da despesa adicional |
| [05](aula-05-revisao-gc-tad-classe-abstrata/) | Revisão geral, Garbage Collector, TAD e classe abstrata | Projeto `CalculoProdutos_2` (hierarquia `Media`/`Cd`/`Dvd`), `@Override`, quatro exemplos completos dos resumos (GC, TAD, classe abstrata, sistema corporativo); mesma correção do `OutsourcedEmployee` |
| [06](aula-06-interfaces-composicao-agregacao-uml/) | Interfaces, composição, agregação e modelagem UML | Aula de **teoria** (sem código executável): slides e resumos de estudo sobre interfaces, composição × agregação e diagrama de classes |
| [07](aula-07-interface-grafica-swing/) | Interface gráfica (Swing) | Telas `InterfaceTela1`, `2` e `3` (formulário com máscaras e *combo boxes*) e a `Calculadora` com eventos; correções de **5 casos de borda** da calculadora e 1 rótulo cortado; capturas de tela |
| [08](aula-08-design-oo-generics-solid/) | Design OO, generics e SOLID | *Mão na Massa 5* (4 exercícios), lista de 12 questões (5 teóricas + 7 práticas, incl. MVC e biblioteca) e avaliativo *Parte II* (ingressos, imóveis, pessoas); código das resoluções de referência extraído, compilado e testado; `.docx` da Parte II com a saída esperada corrigida e nota com o item 4 reconstruído |
| [09](aula-09-jdbc-grasp-solid-gof/) | JDBC, GRASP, SOLID e GoF | Projeto `CadastroAlunos` (Swing + MySQL via JDBC, `PreparedStatement`), roteiro da aula, resumo de estudo e seminário de GRASP do grupo |

As aulas 01 a 09 cobrem todo o material da disciplina enviado até aqui.

## Estrutura

```
programacao-orientada-a-objetos-I/
├── README.md
├── .gitignore
├── aula-01-introducao-e-nivelamento/
│   ├── README.md
│   ├── material/              # slides e enunciado (PDF), originais
│   ├── resolucao/             # nivelamento/ e exercicio-aula-01/, já corrigidos
│   ├── resolucao-original/    # os mesmos arquivos, como foram feitos na aula
│   └── testes/                # casos de teste e executor
├── aula-02-estruturas-de-decisao/        # material/ resolucao/ testes/   (sem alterações no código)
├── aula-03-estruturas-de-repeticao/      # material/ resolucao/ resolucao-original/ testes/
├── aula-04-arraylist-getters-setters-modificadores/
│   ├── material/              # resumo de estudo, foto do UML e projeto "Original" (produtos)
│   ├── resolucao/             # CalculoProdutos/ (corrigido), CalculoProdutos-original-corrigido/, desafio-cadastro-veiculos/, exemplos-do-resumo/
│   ├── resolucao-original/    # CalculoProdutos/ como foi feito na aula
│   └── testes/
├── aula-05-revisao-gc-tad-classe-abstrata/
│   ├── material/              # resumos, revisão (PDF) e UML Midia/Cd/DVD
│   ├── resolucao/             # CalculoProdutos_2/ (corrigido) e exemplos-do-resumo/
│   ├── resolucao-original/    # CalculoProdutos_2/ como foi feito na aula
│   └── testes/
├── aula-06-interfaces-composicao-agregacao-uml/
│   ├── README.md
│   └── material/              # slides e resumos de estudo (sem código)
├── aula-07-interface-grafica-swing/
│   ├── material/  resolucao/  resolucao-original/
│   ├── capturas/              # imagens das telas (geradas em tela virtual)
│   └── testes/                # TesteInterfaces.java + executar-testes.sh
├── aula-08-design-oo-generics-solid/
│   ├── material/              # enunciados (PDF), resoluções de referência (DOCX), resumo (docx de Diego)
│   ├── resolucao/             # mao-na-massa-5/, lista/ (teoria + q05..q12), parte-ii-avaliativo/
│   └── testes/
└── aula-09-jdbc-grasp-solid-gof/
    ├── material/              # resumo, roteiro da aula e seminário de GRASP
    ├── resolucao/CadastroAlunos/   # src/, script.sql, lib/LEIA-ME.md, .vscode/
    └── testes/                # teste de salvarAluno() sem precisar de MySQL
```

## Como usar

1. Instale o **JDK 17 ou superior** (os programas foram compilados e testados com o OpenJDK 21). Confira com `javac -version`. Use o editor de sua preferência (VS Code com *Extension Pack for Java*, IntelliJ, Eclipse).
2. Entre na pasta da aula e leia o `README.md` dela: traz o enunciado, os conceitos, a explicação do código, exemplos de execução e a lista do que foi corrigido.
3. Cada arquivo `.java` dos exercícios é independente. Para rodar um deles na linha de comando:

   ```bash
   cd aula-03-estruturas-de-repeticao/resolucao
   javac -encoding UTF-8 Soma_Numeros_Um_A_Quinze.java
   java Soma_Numeros_Um_A_Quinze
   ```

   Os projetos com pacotes (aulas 4, 5 e 9) são compilados a partir da pasta `src`; o comando exato está no README de cada aula.
4. Cada aula com código tem uma pasta `testes/` com um script que compila tudo e confere a saída (`bash testes/executar-testes.sh`, em Linux, macOS ou Git Bash no Windows). As telas Swing (aulas 7, 8 e 9) são testadas em um ambiente gráfico (em Linux sem monitor, os scripts usam `xvfb-run` se disponível).
5. **Atenção ao separador decimal.** Em um sistema configurado em português do Brasil, `Scanner.nextDouble()` espera **vírgula** (`7,5`) e `printf("%.2f")` imprime com vírgula; `println` de um `double` continua imprimindo com ponto. Se aparecer `InputMismatchException`, normalmente é por digitar `7.5` em vez de `7,5` (ou o contrário, em um sistema em inglês). Os READMEs das aulas 1 a 3 mostram exemplos com vírgula. **Exceção:** os programas de funcionários e mídias das aulas 4 e 5 chamam `Locale.setDefault(Locale.US)` (padrão do exercício original) e, portanto, **usam ponto** (`20.50`), mesmo em um Windows em português; o desafio de veículos da aula 4 usa vírgula. Cada README de aula explica o caso.

## Convenções do repositório

- Uma pasta por aula, nomeada `aula-NN-tema`.
- Material original em `material/`, **sem alterações**. Respostas dos exercícios em `resolucao/` (já corrigidas); quando houve correção, os arquivos como foram feitos na aula ficam preservados em `resolucao-original/`, para comparação. Onde `resolucao-original/` não existe, o código **não precisou de correção**.
- Cada correção no código vem com um comentário `// CORREÇÃO:` no ponto alterado e está listada na tabela de **Correções aplicadas** do README da aula. Os slides e PDFs dos professores nunca foram editados.
- O que foi **acrescentado** a este repositório e não veio do material da aula (testes, capturas de tela, arquivos `LEIA-ME`, cópias corrigidas) vem identificado no README e no cabeçalho do arquivo.
- Os **resumos de estudo** (`.docx`) e os documentos de **resolução de referência** foram **elaborados por Diego** e estão na pasta `material/` sem alterações. O código que aparece neles foi extraído para `resolucao/` somente quando era executável por si só; nesses arquivos a única alteração feita foi nas linhas de `import`, e isso está indicado no cabeçalho de cada arquivo.
- Nenhuma senha, string de conexão real ou arquivo `.env` é guardado no repositório. O projeto da aula 9 traz apenas a configuração padrão de laboratório (`root` e senha vazia em `localhost`), a ser ajustada por quem for rodar.
- Os programas e testes foram executados com o OpenJDK 21. As telas Swing foram exercitadas em uma tela virtual (Xvfb); não foi usado um MySQL real (a gravação no banco foi testada com uma conexão simulada, ver aula 9).

## Arquivos que não foram incluídos

Para respeitar direitos autorais e manter o repositório leve, alguns arquivos recebidos junto com o material **não foram publicados**:

| Arquivo | Motivo |
|---|---|
| Livro *Java: Como Programar* (Deitel & Deitel, Pearson, 2016), em PDF | Obra protegida por direitos autorais; é citado como referência |
| `aula05-arraysearrayslist-deitel.pdf` (slides da editora, aula 3) | Material da editora do livro; consulte o capítulo de arrays e `ArrayList` do Deitel |
| `mysql-connector-j-26.7.0.jar` (aula 9) | Binário de terceiros; a pasta `lib/` traz um `LEIA-ME.md` com o passo a passo para baixar |
| Apresentações de **outros grupos** (SOLID e GoF, aula 9) | Trabalho de colegas; só o seminário do próprio grupo (GRASP) foi incluído |
| Arquivos `.rar` e `.zip` internos da aula (aulas 3, 4 e 5) | Duplicatas ou versões antigas dos projetos que já estão extraídos nas pastas |
| Atalho `Padrões de Projeto em Python.lnk` | Atalho do Windows, sem conteúdo próprio |
| `bin/`, `.idea/`, `.project`, `.classpath`, `*.iml` | Arquivos gerados pelo Eclipse e pelo IntelliJ |

# Aula 09 — JDBC com MySQL, SOLID (L, I, D), GRASP e Gang of Four

Nona e última aula do 3º período de **Programação Orientada a Objetos I**. Tem duas frentes: a **teoria de design** (os três princípios SOLID restantes, os nove padrões **GRASP** e uma introdução aos **padrões GoF**) e a **prática de acesso a banco de dados**: ligar a tela de cadastro da aula 7 a um banco **MySQL** usando **JDBC**, gravando os dados com `PreparedStatement`.

## Contexto

| Item | Detalhe |
|---|---|
| Disciplina | Programação Orientada a Objetos I |
| Instituição | FANS — Faculdade de Nova Serrana |
| Período | 3º período, Engenharia de Software |
| Professor | Felipe de Paula Oliveira |
| Linguagem / banco | Java (OpenJDK 21) e MySQL |
| Material de origem | Roteiro *Aula GUI + Banco* do professor (PDF, 28/05/2026), resumo de estudo da aula (`.docx`, elaborado por Diego), seminário de GRASP do grupo (PDF) e o projeto `CadastroAlunos` |

## Conteúdo desta pasta

```
aula-09-jdbc-grasp-solid-gof/
├── README.md
├── material/                                   # originais, sem alterações
│   ├── roteiro-aula-gui-banco.pdf              # roteiro do professor: banco, driver, Conexao, tela
│   ├── AULA-9-resumo-de-estudo.docx            # resumo: SOLID (L, I, D), GRASP, GoF, JDBC/MySQL
│   └── seminario-grasp-do-grupo.pdf            # seminário de GRASP apresentado pelo grupo
├── resolucao/CadastroAlunos/
│   ├── README.md                               # passo a passo do projeto
│   ├── script.sql                              # cria o banco cadastro_alunos e a tabela aluno
│   ├── src/Conexao.java                        # abre a conexão JDBC
│   ├── src/InterfaceTela3.java                 # a tela da aula 7, agora com salvarAluno()
│   ├── lib/LEIA-ME.md                          # como obter o driver (o .jar NÃO está no repositório)
│   └── .vscode/settings.json                   # faz o VS Code enxergar lib/**/*.jar
└── testes/
    ├── executar-testes.sh
    ├── TesteSalvarAluno.java
    └── ConexaoFalsa.java                       # conexão de mentira usada só nos testes
```

O driver **MySQL Connector/J (`.jar`) não foi incluído**: é um binário de terceiros e pode ser baixado do site oficial (instruções em `lib/LEIA-ME.md`).

## Conceitos

### SOLID — os três princípios restantes

| Sigla | Princípio | Ideia | Exemplo do resumo |
|---|---|---|---|
| **L** | Substituição de Liskov | Um objeto da subclasse deve poder substituir o da superclasse sem quebrar o programa | clássico exemplo de violação: `Quadrado` herdando de `Retangulo` (largura e altura deixam de ser independentes) |
| **I** | Segregação de Interfaces | Várias interfaces pequenas e específicas são melhores que uma grande e genérica | uma interface "gorda" (`trabalhar`, `comer`, `dormir`) obriga quem implementa a fingir comportamentos que não fazem sentido; o certo é separar em interfaces menores |
| **D** | Inversão de Dependência | Módulos de alto nível dependem de **abstrações**, não de implementações concretas | o serviço usa a interface `AlunoRepositorio`, e `MySQLAlunoRepositorio` a implementa |

Com S e O (aula 8), formam os cinco princípios SOLID.

```java
interface AlunoRepositorio { void salvar(Aluno aluno); }

class MySQLAlunoRepositorio implements AlunoRepositorio {
    public void salvar(Aluno aluno) { /* INSERT com JDBC */ }
}

class CadastroService {
    private final AlunoRepositorio repositorio;            // depende da abstração
    CadastroService(AlunoRepositorio repositorio) { this.repositorio = repositorio; }
}
```

Trocar o MySQL por outro banco passa a exigir só uma nova implementação da interface.

### GRASP — nove padrões de atribuição de responsabilidades

*Information Expert* (a responsabilidade fica com quem tem a informação), *Creator* (quem cria o objeto), *Controller* (quem recebe os eventos da interface), *Low Coupling* (baixo acoplamento), *Indirection* (um intermediário reduz o acoplamento direto), *High Cohesion* (alta coesão; o resumo lista os tipos de coesão, de coincidental, a pior, a funcional, a melhor), *Polymorphism*, *Pure Fabrication* e *Protected Variations*. O resumo traz uma tabela geral dos nove. O arquivo `seminario-grasp-do-grupo.pdf` é o seminário preparado pelo grupo sobre o tema.

### Gang of Four (GoF)

Os 23 padrões de projeto do livro da "Gangue dos Quatro" se dividem em três categorias (5 criacionais, 7 estruturais e 11 comportamentais, conforme a lista do resumo):

| Categoria | Problema que resolve | Exemplos |
|---|---|---|
| **Criacionais** | formas organizadas de criar objetos | Singleton, Factory Method, Abstract Factory, Builder, Prototype |
| **Estruturais** | como combinar classes e objetos | Adapter, Composite, Decorator, Facade, Proxy |
| **Comportamentais** | comunicação entre objetos | Strategy, Observer, Command, Template Method, Iterator, State |

### JDBC — o caminho do dado até o banco

JDBC (*Java Database Connectivity*) é a API padrão do Java para falar com bancos relacionais. O fluxo usado na aula:

```
Tela (JFrame) → salvarAluno() → Conexao.conectar() → PreparedStatement → MySQL
```

| Item | Valor no projeto |
|---|---|
| URL | `jdbc:mysql://localhost:3306/cadastro_alunos` (com parâmetros para MySQL 8) |
| Classe do driver | `com.mysql.cj.jdbc.Driver` |
| Porta padrão | 3306 |
| Usuário | `root`, com a senha **em branco no código** (cada pessoa coloca a sua, localmente) |

```java
String sql = "INSERT INTO aluno (nome, endereco, telefone, cpf, tipo_sanguineo, fator_rh, "
           + "curso, contato_emergencia, telefone_contato) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
PreparedStatement stmt = conn.prepareStatement(sql);
stmt.setString(1, txtNome.getText());
// ... demais campos, parâmetros 2 a 9 ...
stmt.executeUpdate();
```

Por que `PreparedStatement` com `?` e não concatenar o texto na consulta: os valores viajam como **parâmetros**, o que evita **injeção de SQL** e problemas com aspas e acentos.

## Atividade prática (`resolucao/CadastroAlunos`)

1. **Banco:** executar `script.sql` no MySQL (Workbench, DBeaver ou `mysql -u root -p`). Cria o banco `cadastro_alunos` e a tabela `aluno` com `id` auto-incremento e os 9 campos do formulário.
2. **Driver:** baixar o MySQL Connector/J e colocar o `.jar` em `lib/` (veja `lib/LEIA-ME.md`).
3. **Senha:** ajustar `SENHA` em `src/Conexao.java` **somente na sua máquina**, sem enviá-la ao GitHub.
4. **Executar** `InterfaceTela3`, preencher o formulário e clicar em **Enviar**: o registro entra na tabela `aluno` e aparece a mensagem *"Aluno cadastrado com sucesso!"*. Sem conexão, aparece *"Não foi possível conectar ao banco de dados."*; se o `INSERT` falhar, *"Erro ao salvar no banco!"*.

Diferenças do PostgreSQL (visto em Banco de Dados), conforme o README do projeto:

| Item | MySQL | PostgreSQL |
|---|---|---|
| Porta padrão | 3306 | 5432 |
| Prefixo da URL JDBC | `jdbc:mysql://` | `jdbc:postgresql://` |
| Classe do driver | `com.mysql.cj.jdbc.Driver` | `org.postgresql.Driver` |
| Auto-incremento | `AUTO_INCREMENT` | `SERIAL` / `IDENTITY` |

## Correções aplicadas

Nenhuma: o código está como foi feito em aula. A única inclusão é o arquivo `lib/LEIA-ME.md`, que explica como obter o driver. Em relação ao roteiro do professor, a versão de Diego da `InterfaceTela3` acrescenta uma verificação `conn == null` antes de gravar, o que evita um erro quando o banco está desligado.

## Pontos de atenção

| Ponto | Observação |
|---|---|
| Segurança | O projeto usa `root` com senha vazia, aceitável **apenas em estudo, em um MySQL local**. Nunca publique a senha real no GitHub; use variável de ambiente ou arquivo de configuração fora do repositório (já ignorados pelo `.gitignore`: `.env`) |
| Parâmetros de URL | `useSSL=false` e `allowPublicKeyRetrieval=true` facilitam o uso local; não são indicados para um servidor de produção |
| Botão Cancelar | Existe na tela, mas **não tem ação**, igual ao roteiro do professor |
| Validação | Os campos não são validados antes de gravar (um formulário vazio grava uma linha vazia) |
| Camadas | Tela, conexão e SQL estão misturadas na mesma classe; os princípios do resumo (D, GRASP *Controller* e *Indirection*) mostram como separar em camadas |

## Como executar

Projeto completo (precisa do MySQL, do `.jar` em `lib/` e de ambiente gráfico), a partir de `resolucao/CadastroAlunos`:

```bash
# Linux / macOS
javac -cp "lib/*" -d out src/*.java
java  -cp "out:lib/*" InterfaceTela3

# Windows (PowerShell / CMD)
javac -cp "lib/*" -d out src/*.java
java  -cp "out;lib/*" InterfaceTela3
```

## Como testar

O teste automático **não precisa de MySQL nem do `.jar`**: troca a classe `Conexao` por uma **conexão de mentira** (`ConexaoFalsa.java`), que apenas anota o SQL e os parâmetros recebidos, e verifica o que `salvarAluno()` envia.

```bash
bash testes/executar-testes.sh
```

Resultado nesta máquina: **7 de 7 verificações OK**: o `INSERT` tem 9 `?` (um para cada coluna), os parâmetros são enviados na ordem 1 a 9 com os valores do formulário, a mensagem de sucesso aparece, e com conexão nula aparece a mensagem de erro de conexão e nada é gravado.

**O que não foi testado:** a gravação real em um MySQL. O ambiente de teste não tem MySQL; o que foi conferido é que o código compila com o driver real e abre o aviso de falha de conexão quando não há banco. Por segurança, não há teste que clique em **Enviar** com a conexão real, pois ele inseriria linhas no seu banco.

## Referências

- Roteiro *Aula GUI + Banco*, resumo de estudo e seminário do grupo (veja `material/`).
- DEITEL, Paul; DEITEL, Harvey. *Java: como programar*. Pearson, 2016 (acesso a banco de dados com JDBC, quando a edição adotada incluir o capítulo).
- GAMMA, Erich et al. *Padrões de projeto: soluções reutilizáveis de software orientado a objetos* (GoF). Bookman.
- Documentação do MySQL Connector/J: <https://dev.mysql.com/doc/connector-j/en/>

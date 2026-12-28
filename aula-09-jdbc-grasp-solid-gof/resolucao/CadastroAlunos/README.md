# CadastroAlunos — GUI Swing + MySQL (JDBC)

Projeto baseado no roteiro da aula de POO (Prof. Felipe de Paula Oliveira, FANS).

## Estrutura

```
CadastroAlunos/
├── .vscode/
│   └── settings.json          # referencia o .jar do driver JDBC
├── lib/
│   └── mysql-connector-j-X.X.X.jar   # você precisa colocar este arquivo aqui
├── src/
│   ├── Conexao.java
│   └── InterfaceTela3.java
└── script.sql                 # cria o banco e a tabela
```

## Passo a passo

1. **Banco de dados**: execute `script.sql` no MySQL (Workbench, DBeaver, extensão
   do VSCode ou terminal `mysql -u root -p`).
2. **Driver JDBC**: baixe o MySQL Connector/J em
   https://dev.mysql.com/downloads/connector/j/ (pacote "Platform Independent",
   formato ZIP/TAR) e coloque o arquivo `.jar` dentro da pasta `lib/`.
3. **VSCode**: com a extensão *Extension Pack for Java* instalada, clique com o
   botão direito no `.jar` dentro de `lib/` e escolha **Add to Java Project** —
   ou simplesmente abra a pasta no VSCode, já que o `settings.json` incluído
   aqui referencia `lib/**/*.jar` automaticamente.
4. **Credenciais**: edite `USUARIO` e `SENHA` em `Conexao.java` com o usuário e
   a senha que você definiu na instalação do seu MySQL local.
5. **Executar**: rode a classe `InterfaceTela3` (ela tem `main`) e clique em
   "Enviar" para gravar um registro na tabela `aluno`.

## Diferenças rápidas em relação ao PostgreSQL

| Item | MySQL | PostgreSQL |
|---|---|---|
| Porta padrão | 3306 | 5432 |
| Prefixo da URL JDBC | `jdbc:mysql://` | `jdbc:postgresql://` |
| Classe do driver | `com.mysql.cj.jdbc.Driver` | `org.postgresql.Driver` |
| Auto-incremento | `AUTO_INCREMENT` | `SERIAL` / `GENERATED ALWAYS AS IDENTITY` |
| Usuário padrão local | `root` | `postgres` |
| Cliente de linha de comando | `mysql` | `psql` |

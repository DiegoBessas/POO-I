# Pasta `lib/` — driver JDBC do MySQL

O arquivo `.jar` do **MySQL Connector/J** **não** é distribuído neste repositório (é um binário de terceiros de ~2,5 MB, que
pode ser baixado gratuitamente do site oficial). Para rodar o projeto:

1. Baixe o MySQL Connector/J em <https://dev.mysql.com/downloads/connector/j/> (opção *Platform Independent*, arquivo ZIP/TAR).
2. Extraia o arquivo `mysql-connector-j-X.Y.Z.jar` e coloque-o **nesta pasta** (`lib/`).
3. No VS Code o `.vscode/settings.json` já aponta para `lib/**/*.jar`. Na linha de comando, use o `.jar` no classpath:

```bash
# Linux / macOS
javac -cp "lib/*" -d out src/*.java
java  -cp "out:lib/*" InterfaceTela3

# Windows (PowerShell / CMD)
javac -cp "lib/*" -d out src/*.java
java  -cp "out;lib/*" InterfaceTela3
```

O projeto foi compilado e executado com a versão 26.7.0 do conector (a mesma usada na aula). Arquivos `.jar` estão no
`.gitignore` do repositório justamente para que o driver não seja enviado por engano.

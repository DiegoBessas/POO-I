import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsável por abrir a conexão JDBC com o MySQL.
 *
 * Diferenças em relação ao que você já conhece do PostgreSQL:
 * - Porta padrão: 3306 (Postgres usa 5432)
 * - Prefixo da URL: jdbc:mysql:// (Postgres usa jdbc:postgresql://)
 * - Classe do driver: com.mysql.cj.jdbc.Driver
 *   (Postgres seria: org.postgresql.Driver)
 * - Usuário padrão de instalação local: root (Postgres normalmente: postgres)
 */
public class Conexao {

    // Ajuste "cadastro_alunos" se você usar outro nome de banco.
    // Os parâmetros depois do "?" evitam os erros mais comuns em instalações
    // novas do MySQL 8+ (SSL exigido por padrão e fuso horário não definido).
    private static final String URL =
            "jdbc:mysql://localhost:3306/cadastro_alunos"
          + "?useSSL=false"
          + "&allowPublicKeyRetrieval=true"
          + "&serverTimezone=America/Sao_Paulo";

    private static final String USUARIO = "root";
    private static final String SENHA = ""; // coloque aqui a senha que você definiu na instalação do MySQL

    public static Connection conectar() {
        try {
            // Em versões modernas do JDBC (4.0+) esta linha é opcional,
            // pois o driver se registra sozinho. Muitos professores ainda
            // pedem para deixá-la explícita, então mantemos por clareza.
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            System.out.println("Driver do MySQL não encontrado. Verifique se o .jar do Connector/J está no classpath (pasta lib/).");
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco de dados.");
            e.printStackTrace();
        }
        return null;
    }
}

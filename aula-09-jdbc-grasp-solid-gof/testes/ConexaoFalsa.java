import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.TreeMap;

/**
 * SUBSTITUTO DE TESTE para a classe Conexao (não faz parte da solução).
 * Em vez de abrir uma conexão MySQL, devolve uma Connection "de mentira" que apenas anota o SQL e os
 * parâmetros enviados ao PreparedStatement. Assim dá para testar salvarAluno() sem banco instalado.
 * O nome da classe precisa ser "Conexao" para que a InterfaceTela3 a use; por isso este arquivo é
 * copiado para uma pasta temporária com o nome Conexao.java pelo script executar-testes.sh.
 */
public class Conexao {
    public static String sqlRecebido;
    public static final TreeMap<Integer, String> parametros = new TreeMap<>();
    public static int execucoes = 0;
    public static boolean simularFalhaDeConexao = false;

    public static Connection conectar() {
        if (simularFalhaDeConexao) return null;
        return (Connection) Proxy.newProxyInstance(Conexao.class.getClassLoader(), new Class<?>[] { Connection.class },
                (proxy, metodo, args) -> {
                    if (metodo.getName().equals("prepareStatement")) {
                        sqlRecebido = (String) args[0];
                        parametros.clear();
                        return Proxy.newProxyInstance(Conexao.class.getClassLoader(), new Class<?>[] { PreparedStatement.class },
                                (p2, m2, a2) -> {
                                    if (m2.getName().equals("setString")) parametros.put((Integer) a2[0], (String) a2[1]);
                                    if (m2.getName().equals("executeUpdate")) { execucoes++; return 1; }
                                    return null;
                                });
                    }
                    return null; // close() e demais métodos
                });
    }
}

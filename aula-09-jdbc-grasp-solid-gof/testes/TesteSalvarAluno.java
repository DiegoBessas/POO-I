import java.awt.Component;
import java.awt.Container;
import java.awt.Window;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.TreeMap;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Testa o método salvarAluno() da InterfaceTela3 SEM precisar de MySQL: a classe Conexao é trocada por um
 * substituto (ConexaoFalsa) que registra o SQL e os parâmetros. Precisa de ambiente gráfico.
 * (xvfb-run -a ... em Linux sem monitor). Chamado pelo script executar-testes.sh.
 */
public class TesteSalvarAluno {
    static int falhas = 0, total = 0;
    static volatile String ultimoDialogo = null;

    static void confere(String nome, Object esperado, Object obtido) {
        total++;
        boolean ok = String.valueOf(esperado).equals(String.valueOf(obtido));
        if (!ok) falhas++;
        System.out.printf("%-5s %-52s esperado='%s' obtido='%s'%n", ok ? "OK" : "FALHA", nome, esperado, obtido);
    }

    static Object campo(Object o, String nome) throws Exception {
        Field f = o.getClass().getDeclaredField(nome);
        f.setAccessible(true);
        return f.get(o);
    }

    static String textos(Container c) {
        StringBuilder sb = new StringBuilder();
        for (Component k : c.getComponents()) {
            if (k instanceof JLabel && ((JLabel) k).getText() != null) sb.append(((JLabel) k).getText());
            if (k instanceof Container) sb.append(textos((Container) k));
        }
        return sb.toString();
    }

    static JButton botao(Container c, String texto) {
        for (Component k : c.getComponents()) {
            if (k instanceof JButton && ((JButton) k).getText().equals(texto)) return (JButton) k;
            if (k instanceof Container) { JButton r = botao((Container) k, texto); if (r != null) return r; }
        }
        return null;
    }

    public static void main(String[] args) throws Exception {
        Thread vigia = new Thread(() -> {
            while (true) {
                try { Thread.sleep(100); } catch (InterruptedException e) { return; }
                for (Window w : Window.getWindows())
                    if (w instanceof JDialog && w.isShowing()) { ultimoDialogo = textos(w); SwingUtilities.invokeLater(w::dispose); }
            }
        });
        vigia.setDaemon(true);
        vigia.start();

        final InterfaceTela3[] t = new InterfaceTela3[1];
        SwingUtilities.invokeAndWait(() -> t[0] = new InterfaceTela3());
        JButton enviar = botao(t[0].getContentPane(), "Enviar");

        System.out.println("== Gravação com dados preenchidos ==");
        SwingUtilities.invokeAndWait(() -> {
            try {
                ((JTextField) campo(t[0], "txtNome")).setText("Maria Souza");
                ((JTextField) campo(t[0], "txtEndereco")).setText("Rua das Flores, 100");
                ((JTextField) campo(t[0], "txtTelefone")).setText("(37)3333-4444");
                ((JTextField) campo(t[0], "txtCPF")).setText("123.456.789-09");
                ((JComboBox<?>) campo(t[0], "cmbTipoSanguineo")).setSelectedItem("AB");
                ((JComboBox<?>) campo(t[0], "cmbFatorRh")).setSelectedItem("-");
                ((JComboBox<?>) campo(t[0], "cmbCurso")).setSelectedItem("Sistemas de Informação");
                ((JTextField) campo(t[0], "txtContatoEmergencia")).setText("João Souza");
                ((JTextField) campo(t[0], "txtTelefoneContato")).setText("(37)5555-6666");
            } catch (Exception e) { throw new RuntimeException(e); }
            enviar.doClick(0);
        });
        Thread.sleep(500);
        long marcadores = Conexao.sqlRecebido.chars().filter(c -> c == '?').count();
        confere("INSERT tem 9 marcadores '?'", 9, marcadores);
        confere("INSERT na tabela aluno", true, Conexao.sqlRecebido.startsWith("INSERT INTO aluno"));
        Map<Integer, String> esperado = new TreeMap<>();
        esperado.put(1, "Maria Souza"); esperado.put(2, "Rua das Flores, 100"); esperado.put(3, "(37)3333-4444");
        esperado.put(4, "123.456.789-09"); esperado.put(5, "AB"); esperado.put(6, "-");
        esperado.put(7, "Sistemas de Informação"); esperado.put(8, "João Souza"); esperado.put(9, "(37)5555-6666");
        confere("parâmetros 1..9 na ordem das colunas", esperado, Conexao.parametros);
        confere("executeUpdate chamado uma vez", 1, Conexao.execucoes);
        confere("diálogo de sucesso", "Aluno cadastrado com sucesso!", ultimoDialogo);

        System.out.println("\n== Falha de conexão (Conexao.conectar() devolve null) ==");
        Conexao.simularFalhaDeConexao = true;
        Conexao.execucoes = 0;
        ultimoDialogo = null;
        SwingUtilities.invokeAndWait(() -> enviar.doClick(0));
        Thread.sleep(500);
        confere("não tenta gravar", 0, Conexao.execucoes);
        confere("diálogo de erro de conexão", "Não foi possível conectar ao banco de dados.", ultimoDialogo);

        System.out.printf("%n%d/%d verificações OK%n", total - falhas, total);
        System.exit(falhas == 0 ? 0 : 1);
    }
}

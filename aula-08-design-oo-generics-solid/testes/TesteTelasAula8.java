import java.awt.Component;
import java.awt.Container;
import java.awt.Window;
import java.lang.reflect.Field;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Teste automatizado (só JDK, sem JUnit) das telas Swing da Aula 8:
 * Questão 5 (MVC), Questão 10 (TelaSimples) e Questão 12 (CadastroAluno).
 * Precisa de ambiente gráfico (em Linux sem monitor: xvfb-run -a java ...).
 * Veja a seção "Como testar" do README da aula para o comando completo.
 */
public class TesteTelasAula8 {
    static int falhas = 0, total = 0;
    static volatile String ultimoDialogo = null;

    static void edt(Runnable r) throws Exception { SwingUtilities.invokeAndWait(r); }

    static void confere(String nome, Object esperado, Object obtido) {
        total++;
        boolean ok = String.valueOf(esperado).equals(String.valueOf(obtido));
        if (!ok) falhas++;
        System.out.printf("%-5s %-58s esperado='%s' obtido='%s'%n", ok ? "OK" : "FALHA", nome, esperado, obtido);
    }

    static void contem(String nome, String trecho, String obtido) {
        total++;
        boolean ok = obtido != null && obtido.contains(trecho);
        if (!ok) falhas++;
        System.out.printf("%-5s %-58s deve conter='%s' obtido='%s'%n", ok ? "OK" : "FALHA", nome, trecho, obtido);
    }

    static void vigiaDeDialogos() {
        Thread t = new Thread(() -> {
            while (true) {
                try { Thread.sleep(100); } catch (InterruptedException e) { return; }
                for (Window w : Window.getWindows()) {
                    if (w instanceof JDialog && w.isShowing()) {
                        ultimoDialogo = textos(w);
                        SwingUtilities.invokeLater(w::dispose);
                    }
                }
            }
        });
        t.setDaemon(true);
        t.start();
    }

    static String textos(Container c) {
        StringBuilder sb = new StringBuilder();
        for (Component k : c.getComponents()) {
            if (k instanceof JLabel && ((JLabel) k).getText() != null) sb.append(((JLabel) k).getText()).append(' ');
            if (k instanceof Container) sb.append(textos((Container) k));
        }
        return sb.toString();
    }

    static Object campo(Object o, String nome) throws Exception {
        Field f = o.getClass().getDeclaredField(nome);
        f.setAccessible(true);
        return f.get(o);
    }

    static JButton botao(Container c, String texto) {
        for (Component k : c.getComponents()) {
            if (k instanceof JButton && ((JButton) k).getText().equals(texto)) return (JButton) k;
            if (k instanceof Container) { JButton r = botao((Container) k, texto); if (r != null) return r; }
        }
        return null;
    }

    public static void main(String[] args) throws Exception {
        vigiaDeDialogos();

        System.out.println("== Questão 10: TelaSimples ==");
        final TelaSimples[] ts = new TelaSimples[1];
        edt(() -> ts[0] = new TelaSimples());
        JTextField campoTexto = (JTextField) campo(ts[0], "campoTexto");
        JButton botao = (JButton) campo(ts[0], "botao");
        JLabel label = (JLabel) campo(ts[0], "labelResultado");
        edt(() -> { campoTexto.setText("Olá, FANS!"); botao.doClick(0); });
        contem("texto digitado aparece no label", "Olá, FANS!", label.getText());
        edt(() -> { campoTexto.setText("   "); botao.doClick(0); });
        contem("campo em branco avisa que nada foi digitado", "Nenhum texto", label.getText());
        edt(() -> ts[0].dispose());

        System.out.println("\n== Questão 5: MVC (View + Controller + Model) ==");
        final AlunoView[] v = new AlunoView[1];
        edt(() -> { v[0] = new AlunoView(); new AlunoController(v[0]); });
        edt(() -> { v[0].txtNome.setText("Diego"); v[0].txtMatricula.setText("2024001"); v[0].btnCadastrar.doClick(0); });
        contem("dados válidos: mensagem de sucesso", "Aluno cadastrado", ((JLabel) campo(v[0], "lblMensagem")).getText());
        edt(() -> { v[0].txtNome.setText(""); v[0].btnCadastrar.doClick(0); });
        contem("nome vazio: mensagem de erro", "preencha todos os campos", ((JLabel) campo(v[0], "lblMensagem")).getText());
        edt(() -> v[0].dispose());

        System.out.println("\n== Questão 12: CadastroAluno ==");
        final CadastroAluno[] c = new CadastroAluno[1];
        edt(() -> c[0] = new CadastroAluno());
        JTextField nome = (JTextField) campo(c[0], "txtNome"), mat = (JTextField) campo(c[0], "txtMatricula"),
                curso = (JTextField) campo(c[0], "txtCurso"), data = (JTextField) campo(c[0], "txtDataNascimento");
        JButton cad = (JButton) campo(c[0], "btnCadastrar");
        JLabel msg = (JLabel) campo(c[0], "lblMensagem");
        edt(() -> cad.doClick(0));
        contem("campos vazios: 'Preencha todos os campos!'", "Preencha todos os campos!", msg.getText());
        edt(() -> { nome.setText("Diego"); mat.setText("2024001"); curso.setText("Engenharia de Software"); data.setText("2000-01-31"); cad.doClick(0); });
        contem("data em formato errado é recusada", "Data inválida", msg.getText());
        ultimoDialogo = null;
        edt(() -> data.setText("31/01/2000"));
        edt(() -> cad.doClick(0));
        Thread.sleep(400);
        contem("dados válidos: 'Aluno cadastrado com sucesso!'", "Aluno cadastrado com sucesso!", msg.getText());
        contem("abre diálogo de confirmação com os dados", "Diego", ultimoDialogo);
        confere("campos são limpos após o cadastro", "", nome.getText() + mat.getText() + curso.getText() + data.getText());
        edt(() -> c[0].dispose());

        System.out.printf("%n%d/%d verificações OK%n", total - falhas, total);
        System.exit(falhas == 0 ? 0 : 1);
    }
}

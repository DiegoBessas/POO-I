import java.awt.Component;
import java.awt.Container;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Window;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Teste automatizado das telas Swing da Aula 7 (sem JUnit; só o JDK).
 *
 * Como executar (a partir da pasta da aula; precisa de um ambiente gráfico):
 *   javac -encoding UTF-8 -d out resolucao/*.java testes/TesteInterfaces.java
 *   java -cp out TesteInterfaces                   -> roda os testes
 *   java -cp out TesteInterfaces capturas          -> além disso, salva PNGs das telas na pasta "capturas"
 * Em Linux sem monitor use:  xvfb-run -a java -cp out TesteInterfaces
 *
 * Para testar a versão original basta compilar resolucao-original/*.java no lugar de resolucao/*.java.
 */
public class TesteInterfaces {

    static int falhas = 0;
    static int total = 0;

    static void edt(Runnable r) throws Exception { SwingUtilities.invokeAndWait(r); }

    static JButton botao(Container c, String texto) {
        for (Component k : c.getComponents()) {
            if (k instanceof JButton && ((JButton) k).getText().equals(texto)) return (JButton) k;
            if (k instanceof Container) {
                JButton r = botao((Container) k, texto);
                if (r != null) return r;
            }
        }
        return null;
    }

    static JTextField visor(Container c) {
        for (Component k : c.getComponents()) {
            if (k instanceof JTextField && !((JTextField) k).isEditable()) return (JTextField) k;
            if (k instanceof Container) {
                JTextField r = visor((Container) k);
                if (r != null) return r;
            }
        }
        return null;
    }

    /** Fecha automaticamente qualquer JOptionPane que apareça (a divisão por zero abre um diálogo modal). */
    static void vigiaDeDialogos() {
        Thread t = new Thread(() -> {
            while (true) {
                try { Thread.sleep(100); } catch (InterruptedException e) { return; }
                for (Window w : Window.getWindows()) {
                    if (w instanceof JDialog && w.isShowing()) SwingUtilities.invokeLater(w::dispose);
                }
            }
        });
        t.setDaemon(true);
        t.start();
    }

    /** Aperta as teclas na ordem e devolve o texto do visor ("EXCECAO: ..." se alguma tecla lançar exceção). */
    static String calculadora(String... teclas) throws Exception {
        final JFrame[] f = new JFrame[1];
        edt(() -> f[0] = novaCalculadora());
        String excecao = null;
        for (String t : teclas) {
            JButton b = botao(f[0].getContentPane(), t);
            try {
                edt(() -> b.doClick(0));
            } catch (java.lang.reflect.InvocationTargetException e) {
                excecao = e.getCause().getClass().getSimpleName();
            }
        }
        final String[] texto = new String[1];
        edt(() -> texto[0] = visor(f[0].getContentPane()).getText());
        edt(() -> f[0].dispose());
        return excecao != null ? "EXCECAO: " + excecao : texto[0];
    }

    static JFrame novaCalculadora() {
        return new Calculadora();
    }

    static void caso(String descricao, String esperado, String... teclas) throws Exception {
        total++;
        String obtido = calculadora(teclas);
        boolean ok = esperado.equals(obtido);
        if (!ok) falhas++;
        System.out.printf("%-5s %-44s teclas=%-12s esperado='%s' obtido='%s'%n", ok ? "OK" : "FALHA", descricao,
                String.join("", teclas), esperado, obtido);
    }

    static void tela(JFrame f, String nome, int componentesEsperados, String pastaCapturas) throws Exception {
        total++;
        Thread.sleep(600);
        int n = f.getContentPane().getComponentCount();
        boolean ok = f.isVisible() && n == componentesEsperados;
        if (!ok) falhas++;
        System.out.printf("%-5s %-44s componentes=%d (esperado %d)%n", ok ? "OK" : "FALHA", nome + " abre e exibe os campos", n,
                componentesEsperados);
        if (pastaCapturas != null) {
            Rectangle b = f.getBounds();
            BufferedImage img = new Robot().createScreenCapture(b);
            new File(pastaCapturas).mkdirs();
            ImageIO.write(img, "png", new File(pastaCapturas, nome + ".png"));
        }
        edt(() -> f.dispose());
    }

    public static void main(String[] args) throws Exception {
        String capturas = args.length > 0 ? args[0] : null;
        vigiaDeDialogos();

        System.out.println("== Telas de cadastro ==");
        final JFrame[] f = new JFrame[1];
        edt(() -> f[0] = new InterfaceTela1());
        tela(f[0], "InterfaceTela1", 2, capturas);
        edt(() -> f[0] = new InterfaceTela2());
        tela(f[0], "InterfaceTela2", 7, capturas);
        edt(() -> f[0] = new InterfaceTela3());
        tela(f[0], "InterfaceTela3", 20, capturas);

        System.out.println("\n== Calculadora: operações básicas ==");
        caso("soma 7 + 3", "10.0", "7", "+", "3", "=");
        caso("subtração 9 - 4", "5.0", "9", "-", "4", "=");
        caso("multiplicação 6 * 7", "42.0", "6", "*", "7", "=");
        caso("divisão 8 / 2", "4.0", "8", "/", "2", "=");
        caso("operações encadeadas 1 + 2 + 3", "6.0", "1", "+", "2", "+", "3", "=");
        caso("multi-dígitos 12 + 30", "42.0", "1", "2", "+", "3", "0", "=");
        caso("divisão por zero mantém o visor (e abre diálogo)", "8.0", "8", "/", "0", "=");
        caso("C limpa o visor", "", "5", "+", "3", "C");

        System.out.println("\n== Calculadora: casos de borda ==");
        caso("'=' sem nenhuma entrada", "", "=");
        caso("operador sem nenhum número", "", "+");
        caso("dígito depois do '=' inicia número novo", "5", "7", "+", "3", "=", "5");
        caso("operador depois do '=' continua o resultado", "20.0", "7", "+", "3", "=", "*", "2", "=");
        caso("operador repetido apenas substitui (7 + + )", "7", "7", "+", "+");
        caso("troca de operador (7 + - 3 =)", "4.0", "7", "+", "-", "3", "=");
        caso("'=' logo após o operador é ignorado (7 + =)", "7", "7", "+", "=");

        System.out.printf("%n%d/%d verificações OK%n", total - falhas, total);
        System.exit(falhas == 0 ? 0 : 1);
    }
}

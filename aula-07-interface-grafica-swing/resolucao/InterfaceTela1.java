import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class InterfaceTela1 extends JFrame {
  private JLabel lblNome;
  private JTextField txtNome;

  public InterfaceTela1() {
    lblNome = new JLabel("Nome");
    txtNome = new JTextField();

    setSize(400, 200);
    setTitle("Tela Inicial");
    setVisible(true);
    setLayout(null);

    lblNome.setBounds(10, 10, 100, 25);
    txtNome.setBounds(50, 10, 200, 25);
    getContentPane().add(lblNome);
    getContentPane().add(txtNome);

    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

  }

  public static void main(String[] args) {
    InterfaceTela1 t1 = new InterfaceTela1();
  }

}

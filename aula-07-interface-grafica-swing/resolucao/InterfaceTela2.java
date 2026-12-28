import java.awt.Container;
import java.text.ParseException;
import javax.swing.*;
import javax.swing.text.MaskFormatter;

public class InterfaceTela2 extends JFrame {

  private JLabel lblNome;
  private JTextField txtNome;
  private JLabel lblCPF;
  private JFormattedTextField txtCPF;
  private JLabel lblTipo;
  private JComboBox cmbTipo;
  // JComboBox<String> tipoUsuarios = new JComboBox<String>();
  private final String[] tiposUsuarios = { "Administrador", "Geral" };

  private JButton btnOk;
  private Container ctn;

  public InterfaceTela2() {
    setSize(400, 300);
    setTitle("Tela Inicial");
    ctn = getContentPane();
    lblNome = new JLabel("Nome");
    txtNome = new JTextField();
    lblCPF = new JLabel("CPF");

    try {
      txtCPF = new JFormattedTextField(new MaskFormatter("###.###.###-##"));
    } catch (ParseException e) {
      e.printStackTrace();
    }

    lblTipo = new JLabel("Tipo de usuário");
    cmbTipo = new JComboBox(tiposUsuarios);

    btnOk = new JButton("Enviar");
    ctn.setLayout(null);

    lblNome.setBounds(0, 0, 100, 25);
    txtNome.setBounds(150, 0, 200, 25);
    lblCPF.setBounds(0, 50, 100, 25);
    txtCPF.setBounds(150, 50, 200, 25);
    lblTipo.setBounds(0, 100, 200, 25);
    cmbTipo.setBounds(150, 100, 200, 25);
    btnOk.setBounds(150, 150, 100, 100);
    ctn.add(lblNome);
    ctn.add(txtNome);
    ctn.add(lblCPF);
    ctn.add(txtCPF);
    ctn.add(lblTipo);
    ctn.add(cmbTipo);
    ctn.add(btnOk);

    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

  }

  public static void main(String[] args) {
    InterfaceTela2 t1 = new InterfaceTela2();
  }

}

import java.awt.Container;
import java.text.ParseException;
import javax.swing.*;
import javax.swing.text.MaskFormatter;

public class InterfaceTela3 extends JFrame {

  // dados aluno
  private JLabel lblNome;
  private JTextField txtNome;
  private JLabel lblEndereco;
  private JTextField txtEndereco;
  private JLabel lblTelefone;
  private JTextField txtTelefone;
  private JLabel lblCPF;
  private JFormattedTextField txtCPF;

  // tipo sanguineo
  private JLabel lblTipoSanguineo;
  private JComboBox cmbTipoSanguineo;
  private final String[] tiposSanguineos = { "A", "B", "AB", "O" };

  // fatorRH
  private JLabel lblFatorRh;
  private JComboBox cmbFatorRh;
  private final String[] fatorRh = { "+", "-" };

  // curso
  private JLabel lblCurso;
  private JComboBox cmbCurso;
  private final String[] curso = { "Engenharia da Computação", "Ciência da Computação", "Sistemas de Informação" };

  // contato emergência
  private JLabel lblContatoEmergencia;
  private JTextField txtContatoEmergencia;
  private JLabel lblTelefoneContato;
  private JTextField txtTelefoneContato;

  // botões
  private JButton btnOk;
  private JButton btnCancelar;
  private Container ctn;

  public InterfaceTela3() {
    setSize(500, 780);
    setTitle("Tela Cadastro");
    ctn = getContentPane(); // contâiner
    lblNome = new JLabel("Nome");
    txtNome = new JTextField();
    lblEndereco = new JLabel("Endereço");
    txtEndereco = new JTextField();
    lblTelefone = new JLabel("Telefone");
    lblCPF = new JLabel("CPF");

    // tratamento de exceção para inserir telefone
    try {
      txtTelefone = new JFormattedTextField(new MaskFormatter("(##)####-####"));
    } catch (ParseException e) {
      e.printStackTrace();
    }
    // tratamento de exceção para inserir cpf
    try {
      txtCPF = new JFormattedTextField(new MaskFormatter("###.###.###-##"));
    } catch (ParseException e) {
      e.printStackTrace();
    }

    // instanciação dos componentes rótulo e dropdown
    lblTipoSanguineo = new JLabel("Tipo Sanguíneo");
    cmbTipoSanguineo = new JComboBox(tiposSanguineos);

    lblFatorRh = new JLabel("Fator");
    cmbFatorRh = new JComboBox(fatorRh);

    lblCurso = new JLabel("Curso");
    cmbCurso = new JComboBox(curso);

    // instanciação dos componentes rótulo e campos de formulário (contato).
    // CORREÇÃO: acento em "Emergência".
    lblContatoEmergencia = new JLabel("Contato de Emergência");
    txtContatoEmergencia = new JTextField();

    lblTelefoneContato = new JLabel("Telefone");

    // tratamento de exceção para inserir telefone do contato
    try {
      txtTelefoneContato = new JFormattedTextField(new MaskFormatter("(##)####-####"));
    } catch (ParseException e) {
      e.printStackTrace();
    }

    // instanciação dos componentes botões
    btnOk = new JButton("Enviar");
    ctn.setLayout(null);

    btnCancelar = new JButton("Cancelar");
    ctn.setLayout(null);

    // coordenadas de posicionamento dos componentes (rótulos e campos de
    // formulário)
    lblNome.setBounds(0, 0, 100, 25); // posição horizontal(largura) , posição vertical(altura), tamanho horizontal
                                      // (largura), tamanho vertical (altura).
    txtNome.setBounds(150, 0, 200, 25);
    lblEndereco.setBounds(0, 30, 100, 25);
    txtEndereco.setBounds(150, 30, 200, 25);
    lblTelefone.setBounds(0, 60, 100, 25);
    txtTelefone.setBounds(150, 60, 200, 25);
    lblCPF.setBounds(0, 90, 100, 25);
    txtCPF.setBounds(150, 90, 200, 25);
    lblTipoSanguineo.setBounds(0, 120, 200, 25);
    cmbTipoSanguineo.setBounds(150, 120, 200, 25);
    lblFatorRh.setBounds(0, 150, 200, 25);
    cmbFatorRh.setBounds(150, 150, 200, 25);
    lblCurso.setBounds(0, 180, 200, 25);
    cmbCurso.setBounds(150, 180, 200, 25);
    // CORREÇÃO: largura do rótulo 100 -> 145 px; com 100 px o texto aparecia cortado ("Contato de Em...").
    lblContatoEmergencia.setBounds(0, 210, 145, 25);
    txtContatoEmergencia.setBounds(150, 210, 200, 25);
    lblTelefoneContato.setBounds(0, 240, 100, 25);
    txtTelefoneContato.setBounds(150, 240, 200, 25);

    // coordenadas de posicionamento dos botões
    btnOk.setBounds(140, 270, 100, 100);
    btnCancelar.setBounds(260, 270, 100, 100);

    // adiciona os componentes no contâiner ctn
    ctn.add(lblNome);
    ctn.add(txtNome);
    ctn.add(lblEndereco);
    ctn.add(txtEndereco);
    ctn.add(lblTelefone);
    ctn.add(txtTelefone);
    ctn.add(lblCPF);
    ctn.add(txtCPF);
    ctn.add(lblTipoSanguineo);
    ctn.add(cmbTipoSanguineo);
    ctn.add(lblFatorRh);
    ctn.add(cmbFatorRh);
    ctn.add(lblCurso);
    ctn.add(cmbCurso);
    ctn.add(lblContatoEmergencia);
    ctn.add(txtContatoEmergencia);
    ctn.add(lblTelefoneContato);
    ctn.add(txtTelefoneContato);
    ctn.add(btnOk);
    ctn.add(btnCancelar);

    setVisible(true); // necessário para visualização da tela
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

  }

  public static void main(String[] args) {
    InterfaceTela3 t1 = new InterfaceTela3();
  }
}
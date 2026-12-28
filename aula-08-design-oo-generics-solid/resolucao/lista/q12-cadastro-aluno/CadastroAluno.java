// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 12).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.
import java.awt.*;
import javax.swing.*;

public class CadastroAluno extends JFrame {

    // Componentes da interface
    private JTextField  txtNome;
    private JTextField  txtMatricula;
    private JTextField  txtCurso;
    private JTextField  txtDataNascimento;
    private JButton     btnCadastrar;
    private JLabel      lblMensagem;

    public CadastroAluno() {
        configurarJanela();
        inicializarComponentes();
        configurarLayout();
        configurarEventos();
        setVisible(true);
    }

    private void configurarJanela() {
        setTitle("Sistema Acadêmico - Cadastro de Aluno");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 320);
        setLocationRelativeTo(null); // centraliza na tela
        setResizable(false);
    }

    private void inicializarComponentes() {
        txtNome           = new JTextField(25);
        txtMatricula      = new JTextField(25);
        txtCurso          = new JTextField(25);
        txtDataNascimento = new JTextField(25);
        txtDataNascimento.setToolTipText("Formato: DD/MM/AAAA");

        btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBackground(new Color(0, 120, 215));
        btnCadastrar.setForeground(Color.WHITE);
        btnCadastrar.setFocusPainted(false);

        lblMensagem = new JLabel("Preencha os campos e clique em Cadastrar.");
        lblMensagem.setHorizontalAlignment(SwingConstants.CENTER);
        lblMensagem.setFont(new Font("SansSerif", Font.ITALIC, 12));
    }

    private void configurarLayout() {
        // Painel principal com GridBagLayout para organização precisa
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(5, 5, 5, 5);
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        gbc.anchor  = GridBagConstraints.WEST;

        // Linha 0: Nome
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        painel.add(new JLabel("Nome do Aluno:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        painel.add(txtNome, gbc);

        // Linha 1: Matrícula
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        painel.add(new JLabel("Matrícula:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        painel.add(txtMatricula, gbc);

        // Linha 2: Curso
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        painel.add(new JLabel("Curso:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        painel.add(txtCurso, gbc);

        // Linha 3: Data de Nascimento
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        painel.add(new JLabel("Data de Nascimento:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        painel.add(txtDataNascimento, gbc);

        // Linha 4: Botão (centralizado, ocupa 2 colunas)
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill  = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        painel.add(btnCadastrar, gbc);

        // Linha 5: Label de mensagem (ocupa 2 colunas)
        gbc.gridy = 5;
        gbc.fill  = GridBagConstraints.HORIZONTAL;
        painel.add(lblMensagem, gbc);

        add(painel);
    }

    private void configurarEventos() {
        btnCadastrar.addActionListener(e -> processarCadastro());
    }

    private void processarCadastro() {
        String nome           = txtNome.getText().trim();
        String matricula      = txtMatricula.getText().trim();
        String curso          = txtCurso.getText().trim();
        String dataNascimento = txtDataNascimento.getText().trim();

        // Validação: nenhum campo pode estar vazio
        if (nome.isEmpty() || matricula.isEmpty() || curso.isEmpty() || dataNascimento.isEmpty()) {
            lblMensagem.setText("⚠ Preencha todos os campos!");
            lblMensagem.setForeground(Color.RED);
            return;
        }

        // Validação simples do formato da data (DD/MM/AAAA)
        if (!dataNascimento.matches("\\d{2}/\\d{2}/\\d{4}")) {
            lblMensagem.setText("⚠ Data inválida! Use o formato DD/MM/AAAA.");
            lblMensagem.setForeground(new Color(200, 100, 0));
            return;
        }

        // Tudo válido — exibe mensagem de sucesso
        lblMensagem.setText("✔ Aluno cadastrado com sucesso!");
        lblMensagem.setForeground(new Color(0, 130, 0));

        // Opcional: exibe os dados em um diálogo de confirmação
        JOptionPane.showMessageDialog(this,
            "Aluno cadastrado:\n" +
            "Nome: "     + nome           + "\n" +
            "Matrícula: " + matricula      + "\n" +
            "Curso: "    + curso          + "\n" +
            "Nascimento: " + dataNascimento,
            "Cadastro Realizado",
            JOptionPane.INFORMATION_MESSAGE);

        // Limpa os campos após cadastro bem-sucedido
        txtNome.setText("");
        txtMatricula.setText("");
        txtCurso.setText("");
        txtDataNascimento.setText("");
        txtNome.requestFocus();
    }

    public static void main(String[] args) {
        // Garante execução na Event Dispatch Thread — boa prática Swing
        SwingUtilities.invokeLater(CadastroAluno::new);
    }
}

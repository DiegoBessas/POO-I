// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 5).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.
import java.awt.*;
import javax.swing.*;

// ===== VIEW =====
class AlunoView extends JFrame {
    JTextField txtNome     = new JTextField(20);
    JTextField txtMatricula = new JTextField(20);
    JButton    btnCadastrar = new JButton("Cadastrar");
    JLabel     lblMensagem  = new JLabel("Preencha os campos acima.");

    public AlunoView() {
        setTitle("Cadastro de Aluno - MVC");
        setLayout(new FlowLayout());
        add(new JLabel("Nome:"));      add(txtNome);
        add(new JLabel("Matrícula:")); add(txtMatricula);
        add(btnCadastrar);
        add(lblMensagem);
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public String getNome()       { return txtNome.getText(); }
    public String getMatricula()  { return txtMatricula.getText(); }
    public void setMensagem(String msg) { lblMensagem.setText(msg); }
}

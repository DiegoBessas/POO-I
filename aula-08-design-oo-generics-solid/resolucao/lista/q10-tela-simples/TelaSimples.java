// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 10).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.
import java.awt.*;
import javax.swing.*;

public class TelaSimples extends JFrame {

    private JTextField campoTexto;
    private JButton    botao;
    private JLabel     labelResultado;

    public TelaSimples() {
        // Configurações gerais da janela
        setTitle("Demonstração Swing - POO I");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));
        setSize(350, 180);
        setLocationRelativeTo(null); // centraliza na tela

        // Criação dos componentes
        campoTexto     = new JTextField(20);
        botao          = new JButton("Exibir Mensagem");
        labelResultado = new JLabel("O texto digitado aparecerá aqui.");

        // Registro do ActionListener — ao clicar no botão, executa a lógica
        botao.addActionListener(e -> {
            String textoDigitado = campoTexto.getText();
            if (textoDigitado.isBlank()) {
                labelResultado.setText("⚠ Nenhum texto foi digitado.");
            } else {
                labelResultado.setText("✔ " + textoDigitado);
            }
        });

        // Adição dos componentes ao JFrame
        add(new JLabel("Digite algo:"));
        add(campoTexto);
        add(botao);
        add(labelResultado);

        setVisible(true);
    }

    public static void main(String[] args) {
        // Boa prática: inicializar Swing na Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(TelaSimples::new);
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculadora extends JFrame implements ActionListener {
    private JTextField display;
    private JPanel panel;
    private StringBuilder currentInput = new StringBuilder();
    private String operator = "";
    private double result = 0;
    private boolean isOperatorClicked = false;
    // CORREÇÃO: indica que o display mostra o resultado de um "="; o próximo dígito digitado
    // começa um número novo em vez de ser concatenado ao resultado (antes: 7+3=5 mostrava 10.05).
    private boolean showingResult = false;

    public Calculadora() {
        // Configurações da janela principal
        setTitle("Calculadora");
        setSize(200, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Display
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 40));
        add(display, BorderLayout.NORTH);

        // Painel para os botões
        panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 4, 4));
        add(panel, BorderLayout.CENTER);

        // Botões de 0-9 e operadores
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 12));
            button.addActionListener(this);
            panel.add(button);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.charAt(0) >= '0' && command.charAt(0) <= '9') {
            if (isOperatorClicked || showingResult) {
                currentInput.setLength(0);
                isOperatorClicked = false;
                showingResult = false;
            }
            currentInput.append(command);
            display.setText(currentInput.toString());
        } else if (command.equals("C")) {
            currentInput.setLength(0);
            display.setText("");
            result = 0;
            operator = "";
            isOperatorClicked = false;
            showingResult = false;
        } else if (command.equals("=")) {
            // CORREÇÃO: só calcula se existe operador, o segundo número foi digitado e há algo no visor.
            // Antes, "=" logo após um operador reaproveitava o número anterior (7+= dava 14).
            if (!operator.isEmpty() && !isOperatorClicked && currentInput.length() > 0) {
                double input = Double.parseDouble(currentInput.toString());
                calculate(input);
                display.setText(String.valueOf(result));
                operator = "";
                currentInput.setLength(0);
                currentInput.append(result);
                showingResult = true;
            }
        } else {
            // CORREÇÃO 1: operador pressionado sem nenhum número digitado lançava
            // NumberFormatException (empty String). Agora o clique é simplesmente ignorado.
            if (currentInput.length() == 0) {
                return;
            }
            // CORREÇÃO 2: dois operadores seguidos (7+- ou 7++) recalculavam com o mesmo número
            // (7+- virava 14-). Agora o segundo operador apenas substitui o primeiro.
            if (isOperatorClicked) {
                operator = command;
                return;
            }
            showingResult = false;
            if (!operator.isEmpty()) {
                double input = Double.parseDouble(currentInput.toString());
                calculate(input);
                display.setText(String.valueOf(result));
            } else {
                result = Double.parseDouble(currentInput.toString());
            }
            operator = command;
            isOperatorClicked = true;
        }
    }

    private void calculate(double input) {
        switch (operator) {
            case "+":
                result += input;
                break;
            case "-":
                result -= input;
                break;
            case "*":
                result *= input;
                break;
            case "/":
                if (input != 0) {
                    result /= input;
                } else {
                    JOptionPane.showMessageDialog(this, "Erro: Divisão por zero");
                }
                break;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculadora calc = new Calculadora();
            calc.setVisible(true);
        });
    }
}

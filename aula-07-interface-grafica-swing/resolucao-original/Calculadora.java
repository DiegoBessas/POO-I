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
            if (isOperatorClicked) {
                currentInput.setLength(0);
                isOperatorClicked = false;
            }
            currentInput.append(command);
            display.setText(currentInput.toString());
        } else if (command.equals("C")) {
            currentInput.setLength(0);
            display.setText("");
            result = 0;
            operator = "";
        } else if (command.equals("=")) {
            if (!operator.isEmpty()) {
                double input = Double.parseDouble(currentInput.toString());
                calculate(input);
                display.setText(String.valueOf(result));
                operator = "";
                currentInput.setLength(0);
                currentInput.append(result);
            }
        } else {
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

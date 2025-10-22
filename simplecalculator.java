import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

public class simplecalculator extends JFrame implements ActionListener {
    private JTextField inputDisplay, resultDisplay;
    private double num1, num2, result;
    private char operator;

    public simplecalculator() {
        setTitle("Simple Calculator");
        setSize(350, 570);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        JPanel displayPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        displayPanel.setBackground(Color.BLACK);
        Border border = BorderFactory.createLineBorder(Color.YELLOW, 2);

        inputDisplay = new JTextField("MATH");
        inputDisplay.setFont(new Font("Arial", Font.BOLD, 22));
        inputDisplay.setEditable(false);
        inputDisplay.setBackground(Color.BLACK);
        inputDisplay.setForeground(Color.YELLOW);
        inputDisplay.setHorizontalAlignment(JTextField.LEFT);
        inputDisplay.setBorder(border);

        resultDisplay = new JTextField("RESULT");
        resultDisplay.setFont(new Font("Arial", Font.BOLD, 26));
        resultDisplay.setEditable(false);
        resultDisplay.setBackground(Color.BLACK);
        resultDisplay.setForeground(Color.WHITE);
        resultDisplay.setHorizontalAlignment(JTextField.LEFT);
        resultDisplay.setBorder(border);

        displayPanel.add(inputDisplay);
        displayPanel.add(resultDisplay);
        add(displayPanel, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 10, 10));
        panel.setBackground(Color.BLACK);

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+",
                "<--"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 22));
            if (text.equals("5")) {
                button.setBackground(Color.WHITE);
                button.setForeground(Color.BLACK);
            } else if (text.equals("<--")) {
                button.setBackground(Color.RED);
                button.setForeground(Color.WHITE);
            } else {
                button.setBackground(Color.YELLOW);
                button.setForeground(Color.BLACK);
            }
            button.setFocusPainted(false);
            button.addActionListener(this);
            panel.add(button);
        }

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(Color.YELLOW);
        JLabel label = new JLabel("SAFOLLOR PORA HUB");
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(Color.BLACK);
        bottomPanel.add(label);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.BLACK);
        mainPanel.add(panel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
        getContentPane().setBackground(Color.BLACK);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.charAt(0) >= '0' && command.charAt(0) <= '9') {
            if (inputDisplay.getText().equals("MATH")) inputDisplay.setText("");
            inputDisplay.setText(inputDisplay.getText() + command);
        } else if (command.equals("C")) {
            inputDisplay.setText("MATH");
            resultDisplay.setText("RESULT");
            num1 = num2 = result = 0;
        } else if (command.equals("<--")) {
            String text = inputDisplay.getText();
            if (!text.equals("MATH") && text.length() > 0)
                inputDisplay.setText(text.substring(0, text.length() - 1));
        } else if (command.equals("+") || command.equals("-") ||
                 command.equals("*") || command.equals("/")) {
            if (inputDisplay.getText().equals("MATH") || inputDisplay.getText().isEmpty()) return;
            num1 = Double.parseDouble(inputDisplay.getText());
            operator = command.charAt(0);
            inputDisplay.setText(inputDisplay.getText() + operator);
        } else if (command.equals("=")) {
            try {
                String expression = inputDisplay.getText();
                String[] parts = expression.split("[+\\-*/]");
                if (parts.length < 2) return;
                num2 = Double.parseDouble(parts[1]);
                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/':
                        if (num2 != 0) result = num1 / num2;
                        else {
                            resultDisplay.setText("Error");
                            return;
                        }
                        break;
                }
                resultDisplay.setText(String.valueOf(result));
            } catch (Exception ex) {
                resultDisplay.setText("Error");
            }
        }
    }

    public static void main(String[] args) {
        new simplecalculator();
    }
}

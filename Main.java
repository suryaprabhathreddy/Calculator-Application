import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}

class Calculator extends JFrame {
    private final JTextField display = new JTextField();
    private double result = 0;
    private String lastOp = "=";
    private boolean startNumber = true;

    public Calculator() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400);
        setLocationRelativeTo(null);

        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.PLAIN, 36));
        display.setPreferredSize(new Dimension(0, 80));
        display.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        add(display, BorderLayout.NORTH);

        setSize(350, 500);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        String[] buttons = {
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0",".","=","+"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.addActionListener(this::onButtonClick);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    private void onButtonClick(ActionEvent e) {
        String cmd = e.getActionCommand();
        if ("0123456789.".contains(cmd)) {
            if (startNumber) {
                display.setText(cmd.equals(".") ? "0." : cmd);
                startNumber = false;
            } else {
                if (cmd.equals(".") && display.getText().contains(".")) return;
                display.setText(display.getText() + cmd);
            }
        } else {
            if (startNumber) {
                if (cmd.equals("-")) {
                    display.setText("-");
                    startNumber = false;
                } else {
                    lastOp = cmd;
                }
            } else {
                double x;
                try {
                    x = Double.parseDouble(display.getText());
                } catch (NumberFormatException ex) {
                    display.setText("Error");
                    startNumber = true;
                    return;
                }
                calculate(x);
                display.setText(Double.toString(result));
                lastOp = cmd;
                startNumber = true;
            }
        }
    }

    private void calculate(double x) {
        switch (lastOp) {
            case "+" -> result += x;
            case "-" -> result -= x;
            case "*" -> result *= x;
            case "/" -> {
                if (x == 0) {
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero", "Error", JOptionPane.ERROR_MESSAGE);
                    result = 0;
                } else result /= x;
            }
            case "=" -> result = x;
        }
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class S9_3 {
    private String currentInput = "";
    private String operator = "";
    private double firstNum = 0;
    private boolean startNewInput = true;

    public static void main(String[] args) {
        new S9_3();
    }

    public S9_3() {
        JFrame frame = new JFrame("计算器");
        frame.setSize(300, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("宋体", Font.BOLD, 24));
        mainPanel.add(display, BorderLayout.NORTH);

        String[] buttonLabels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };

        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("宋体", Font.BOLD, 18));
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    String cmd = e.getActionCommand();
                    handleInput(cmd, display);
                }
            });
            buttonPanel.add(button);
        }

        JPanel clearPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        JButton clearBtn = new JButton("清除");
        clearBtn.setFont(new Font("宋体", Font.BOLD, 16));
        clearBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                currentInput = "";
                operator = "";
                firstNum = 0;
                startNewInput = true;
                display.setText("0");
            }
        });

        JButton backspaceBtn = new JButton("退格");
        backspaceBtn.setFont(new Font("宋体", Font.BOLD, 16));
        backspaceBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (currentInput.length() > 0) {
                    currentInput = currentInput.substring(0, currentInput.length() - 1);
                    display.setText(currentInput.isEmpty() ? "0" : currentInput);
                }
            }
        });
        clearPanel.add(backspaceBtn);
        clearPanel.add(clearBtn);

        mainPanel.add(clearPanel, BorderLayout.SOUTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private void handleInput(String cmd, JTextField display) {
        if (cmd.matches("[0-9]")) {
            if (startNewInput) {
                currentInput = cmd;
                startNewInput = false;
            } else {
                currentInput += cmd;
            }
            display.setText(currentInput);
        } else if (cmd.equals(".")) {
            if (startNewInput) {
                currentInput = "0.";
                startNewInput = false;
            } else if (!currentInput.contains(".")) {
                currentInput += ".";
            }
            display.setText(currentInput);
        } else if (cmd.matches("[+\\-*/]")) {
            if (!currentInput.isEmpty()) {
                firstNum = Double.parseDouble(currentInput);
                operator = cmd;
                startNewInput = true;
            }
        } else if (cmd.equals("=")) {
            if (!operator.isEmpty() && !currentInput.isEmpty()) {
                double secondNum = Double.parseDouble(currentInput);
                double result = 0;
                switch (operator) {
                    case "+":
                        result = firstNum + secondNum;
                        break;
                    case "-":
                        result = firstNum - secondNum;
                        break;
                    case "*":
                        result = firstNum * secondNum;
                        break;
                    case "/":
                        if (secondNum != 0) {
                            result = firstNum / secondNum;
                        } else {
                            display.setText("Error");
                            currentInput = "";
                            operator = "";
                            firstNum = 0;
                            startNewInput = true;
                            return;
                        }
                        break;
                }
                String resultStr = (result == (long) result) ? String.valueOf((long) result) : String.valueOf(result);
                display.setText(resultStr);
                currentInput = resultStr;
                operator = "";
                startNewInput = true;
            }
        }
    }
}

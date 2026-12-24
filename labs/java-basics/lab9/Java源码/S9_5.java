import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;

public class S9_5 {
    private JFrame frame;
    private JTextField loanAmountField;
    private JTextField monthlyRateField;
    private JTextField yearsField;
    private JTextField startYearField;
    private JTextField startMonthField;
    private JTextArea resultArea;

    public static void main(String[] args) {
        new S9_5();
    }

    public S9_5() {
        frame = new JFrame("房贷计算器");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel loanAmountLabel = new JLabel("贷款金额（元）：");
        loanAmountField = new JTextField();

        JLabel monthlyRateLabel = new JLabel("月利率（%）：");
        monthlyRateField = new JTextField();

        JLabel yearsLabel = new JLabel("贷款年限：");
        yearsField = new JTextField();

        JLabel startYearLabel = new JLabel("还款起始年：");
        startYearField = new JTextField();

        JLabel startMonthLabel = new JLabel("还款起始月：");
        startMonthField = new JTextField();

        inputPanel.add(loanAmountLabel);
        inputPanel.add(loanAmountField);
        inputPanel.add(monthlyRateLabel);
        inputPanel.add(monthlyRateField);
        inputPanel.add(yearsLabel);
        inputPanel.add(yearsField);
        inputPanel.add(startYearLabel);
        inputPanel.add(startYearField);
        inputPanel.add(startMonthLabel);
        inputPanel.add(startMonthField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        JButton calculateBtn = new JButton("计算");
        JButton clearBtn = new JButton("清空");
        JButton exitBtn = new JButton("退出");
        buttonPanel.add(calculateBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(exitBtn);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        calculateBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateMortgage();
            }
        });

        clearBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loanAmountField.setText("");
                monthlyRateField.setText("");
                yearsField.setText("");
                startYearField.setText("");
                startMonthField.setText("");
                resultArea.setText("");
            }
        });

        exitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        frame.setVisible(true);
    }

    private void calculateMortgage() {
        try {
            double loanAmount = Double.parseDouble(loanAmountField.getText());
            double monthlyRatePercent = Double.parseDouble(monthlyRateField.getText());
            int years = Integer.parseInt(yearsField.getText());
            int startYear = Integer.parseInt(startYearField.getText());
            int startMonth = Integer.parseInt(startMonthField.getText());

            if (monthlyRatePercent <= 0 || monthlyRatePercent > 100) {
                JOptionPane.showMessageDialog(frame, "月利率应在0-100之间！", "输入错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (years <= 0) {
                JOptionPane.showMessageDialog(frame, "贷款年限应为正数！", "输入错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (startMonth < 1 || startMonth > 12) {
                JOptionPane.showMessageDialog(frame, "月份应在1-12之间！", "输入错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int totalMonths = years * 12;
            double monthlyRate = monthlyRatePercent / 100.0;
            double monthlyPrincipal = loanAmount / totalMonths;

            DecimalFormat df = new DecimalFormat("#,##0.00");

            StringBuilder sb = new StringBuilder();
            sb.append("========== 房贷还款计划 ==========\n\n");
            sb.append("贷款金额：").append(df.format(loanAmount)).append(" 元\n");
            sb.append("月利率：").append(df.format(monthlyRatePercent)).append("%\n");
            sb.append("贷款年限：").append(years).append(" 年\n");
            sb.append("还款起始：").append(startYear).append("年").append(startMonth).append("月\n");
            sb.append("每月等额本金：").append(df.format(monthlyPrincipal)).append(" 元\n\n");
            sb.append("----------------------------------------\n");
            sb.append(String.format("%-8s %-12s %-12s %-12s %-12s\n", "月份", "本金余额", "月还本金", "月还利息", "月还本息"));
            sb.append("----------------------------------------\n");

            double remainingPrincipal = loanAmount;
            int currentYear = startYear;
            int currentMonth = startMonth;

            for (int i = 1; i <= totalMonths; i++) {
                double monthlyInterest = remainingPrincipal * monthlyRate;
                double monthlyPayment = monthlyPrincipal + monthlyInterest;

                String monthStr = currentYear + "." + (currentMonth < 10 ? "0" + currentMonth : currentMonth);

                sb.append(String.format("%-8s %-12s %-12s %-12s %-12s\n",
                    monthStr,
                    df.format(remainingPrincipal),
                    df.format(monthlyPrincipal),
                    df.format(monthlyInterest),
                    df.format(monthlyPayment)));

                remainingPrincipal -= monthlyPrincipal;

                currentMonth++;
                if (currentMonth > 12) {
                    currentMonth = 1;
                    currentYear++;
                }
            }

            sb.append("----------------------------------------\n");
            double totalPayment = 0;
            remainingPrincipal = loanAmount;
            for (int i = 0; i < totalMonths; i++) {
                double monthlyInterest = remainingPrincipal * monthlyRate;
                totalPayment += (monthlyPrincipal + monthlyInterest);
                remainingPrincipal -= monthlyPrincipal;
            }
            sb.append("还款总额：").append(df.format(totalPayment)).append(" 元\n");
            sb.append("利息总额：").append(df.format(totalPayment - loanAmount)).append(" 元\n");

            resultArea.setText(sb.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "请输入有效的数字！", "输入错误", JOptionPane.ERROR_MESSAGE);
        }
    }
}

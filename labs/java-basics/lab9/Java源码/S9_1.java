import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class S9_1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("用户登录");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel userLabel = new JLabel("用户名：");
        JTextField userField = new JTextField();

        JLabel passLabel = new JLabel("密码：");
        JPasswordField passField = new JPasswordField();

        JButton loginBtn = new JButton("登录");
        JButton cancelBtn = new JButton("取消");

        panel.add(userLabel);
        panel.add(userField);
        panel.add(passLabel);
        panel.add(passField);
        panel.add(loginBtn);
        panel.add(cancelBtn);

        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText();
                String password = new String(passField.getPassword());

                if ("admin".equals(username) && "123".equals(password)) {
                    JOptionPane.showMessageDialog(frame, "登录成功！", "提示", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "无法登录，用户名或密码错误！", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        passField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loginBtn.doClick();
            }
        });

        cancelBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                userField.setText("");
                passField.setText("");
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }
}

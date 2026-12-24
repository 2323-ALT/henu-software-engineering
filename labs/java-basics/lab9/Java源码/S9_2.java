import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class S9_2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("文件管理");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        JPanel fileNamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel fileNameLabel = new JLabel("文件名：");
        JTextField fileNameField = new JTextField(30);
        fileNamePanel.add(fileNameLabel);
        fileNamePanel.add(fileNameField);

        JPanel filePathPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel filePathLabel = new JLabel("保存路径：");
        JTextField filePathField = new JTextField(30);
        filePathPanel.add(filePathLabel);
        filePathPanel.add(filePathField);

        topPanel.add(fileNamePanel);
        topPanel.add(filePathPanel);

        JTextArea contentArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(contentArea);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton saveBtn = new JButton("保存");
        JButton clearBtn = new JButton("清空");
        JButton exitBtn = new JButton("退出");
        bottomPanel.add(saveBtn);
        bottomPanel.add(clearBtn);
        bottomPanel.add(exitBtn);

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        saveBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String fileName = fileNameField.getText().trim();
                String filePath = filePathField.getText().trim();
                String content = contentArea.getText();

                if (fileName.isEmpty() || filePath.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "请输入文件名和保存路径！", "警告", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                File dir = new File(filePath);
                if (!dir.exists()) {
                    dir.mkdirs();
                }

                File file = new File(dir, fileName);
                try {
                    FileWriter writer = new FileWriter(file);
                    writer.write(content);
                    writer.close();
                    JOptionPane.showMessageDialog(frame, "文件保存成功！", "提示", JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "保存失败：" + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        clearBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                contentArea.setText("");
            }
        });

        exitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        frame.setVisible(true);
    }
}

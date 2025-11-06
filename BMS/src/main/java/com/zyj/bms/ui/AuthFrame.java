package com.zyj.bms.ui;

import javax.swing.*;
import java.awt.*;
import com.zyj.bms.model.Admin;
import com.zyj.bms.model.Reader;
import com.zyj.bms.service.AdminService;
import com.zyj.bms.service.ReaderService;

public class AuthFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;
    private ReaderService readerService = new ReaderService();
    private AdminService adminService = new AdminService();

    public AuthFrame() {
        setTitle("登录/注册");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        JLabel usernameLabel = new JLabel("用户名:");
        usernameField = new JTextField();
        JLabel passwordLabel = new JLabel("密码:");
        passwordField = new JPasswordField();

        JLabel roleLabel = new JLabel("身份:");
        roleBox = new JComboBox<>(new String[]{"用户", "管理员"});

        JButton loginButton = new JButton("登录");
        JButton registerButton = new JButton("注册（仅用户）");
        JButton backButton = new JButton("返回主界面");

        loginButton.addActionListener(e -> login());
        registerButton.addActionListener(e -> register());
        backButton.addActionListener(e -> {
            dispose();
            new MainFrame();
        });

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(roleLabel);
        panel.add(roleBox);
        panel.add(loginButton);
        panel.add(registerButton);
        panel.add(backButton);

        add(panel);
        setVisible(true);
    }

    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String role = (String) roleBox.getSelectedItem();

        if ("用户".equals(role)) {
            Reader reader = readerService.login(username, password);
            if (reader != null) {
                JOptionPane.showMessageDialog(this, "用户登录成功");
                dispose();
                new DashboardFrame();
            } else {
                JOptionPane.showMessageDialog(this, "用户名或密码错误");
            }
        } else {
            Admin admin = adminService.login(username, password);
            if (admin != null) {
                JOptionPane.showMessageDialog(this, "管理员登录成功");
                dispose();
                new DashboardFrame();
            } else {
                JOptionPane.showMessageDialog(this, "用户名或密码错误");
            }
        }
    }

    private void register() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        Reader reader = new Reader();
        reader.setUserName(username);
        reader.setPassword(password);

        try {
            readerService.register(reader);
            JOptionPane.showMessageDialog(this, "注册成功，请登录");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "注册失败: " + e.getMessage());
        }
    }
}


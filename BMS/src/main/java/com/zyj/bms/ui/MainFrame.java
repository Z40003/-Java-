package com.zyj.bms.ui;

import javax.swing.*;
import java.awt.event.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("图书管理系统 - 主界面");
        setSize(300, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton loginRegisterBtn = new JButton("登录/注册");
        JButton queryBookBtn = new JButton("图书查询");

        JPanel panel = new JPanel();
        panel.add(loginRegisterBtn);
        panel.add(queryBookBtn);
        add(panel);

        loginRegisterBtn.addActionListener(e -> {
            dispose();
            new AuthFrame();
        });

        queryBookBtn.addActionListener(e -> {
            dispose();
            new BookQueryFrame();
        });

        setVisible(true);
    }

}


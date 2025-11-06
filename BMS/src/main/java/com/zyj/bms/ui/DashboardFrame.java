package com.zyj.bms.ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {
        setTitle("功能选择界面");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1, 10, 10));

        JButton lendButton = new JButton("图书借还");
        JButton recordButton = new JButton("借阅情况查询");
        JButton backButton = new JButton("返回主界面");

        lendButton.addActionListener(e -> {
            dispose();
            new BookLendFrame(); // 借还界面
        });

        recordButton.addActionListener(e -> {
            dispose();
            new LendRecordFrame(); // 借阅情况界面
        });

        backButton.addActionListener(e -> {
            dispose();
            new MainFrame(); // 回到主界面
        });

        add(lendButton);
        add(recordButton);
        add(backButton);

        setVisible(true);
    }
}

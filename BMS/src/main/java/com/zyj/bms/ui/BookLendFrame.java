package com.zyj.bms.ui;

import com.zyj.bms.service.LendService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class BookLendFrame extends JFrame {
    private JTextField readerIdField;
    private JTextField bookIdField;
    private JButton lendButton;
    private JButton returnButton;
    private JButton backButton;
    private JTextArea outputArea;

    private LendService lendService = new LendService();

    public BookLendFrame() {
        setTitle("图书借还界面");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2, 10, 10));

        readerIdField = new JTextField();
        bookIdField = new JTextField();
        lendButton = new JButton("借书");
        returnButton = new JButton("还书");
        backButton = new JButton("返回主界面");

        inputPanel.add(new JLabel("读者ID:"));
        inputPanel.add(readerIdField);
        inputPanel.add(new JLabel("图书ID:"));
        inputPanel.add(bookIdField);
        inputPanel.add(lendButton);
        inputPanel.add(returnButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);

        lendButton.addActionListener((ActionEvent e) -> {
            try {
                Long readerId = Long.parseLong(readerIdField.getText().trim());
                Long bookId = Long.parseLong(bookIdField.getText().trim());
                lendService.lendBook(readerId, bookId);
                outputArea.append("借书成功\n");
            } catch (NumberFormatException ex) {
                outputArea.append("请输入合法的ID\n");
            }
        });

        returnButton.addActionListener((ActionEvent e) -> {
            try {
                Long readerId = Long.parseLong(readerIdField.getText().trim());
                Long bookId = Long.parseLong(bookIdField.getText().trim());
                lendService.returnBook(readerId, bookId);
                outputArea.append("还书成功\n");
            } catch (NumberFormatException ex) {
                outputArea.append("请输入合法的ID\n");
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new MainFrame();
        });

        setVisible(true);
    }
}


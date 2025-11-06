package com.zyj.bms.ui;

import com.zyj.bms.model.Lend;
import com.zyj.bms.service.LendService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class LendRecordFrame extends JFrame {
    private JTextField inputField;
    private JButton searchByReaderButton;
    private JButton searchByBookButton;
    private JTextArea resultArea;
    private JButton backButton;

    private LendService lendService = new LendService();

    public LendRecordFrame() {
        setTitle("借阅情况查询");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        inputField = new JTextField();
        searchByReaderButton = new JButton("按读者ID查询");
        searchByBookButton = new JButton("按图书ID查询");
        inputPanel.add(inputField);
        inputPanel.add(searchByReaderButton);
        inputPanel.add(searchByBookButton);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        backButton = new JButton("返回主界面");

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);

        searchByReaderButton.addActionListener(e -> {
            try {
                long readerId = Long.parseLong(inputField.getText().trim());
                List<Lend> lends = lendService.getLendByReaderId(readerId);
                showResult(lends);
            } catch (NumberFormatException ex) {
                resultArea.setText("请输入合法的读者ID\n");
            }
        });

        searchByBookButton.addActionListener(e -> {
            try {
                long bookId = Long.parseLong(inputField.getText().trim());
                List<Lend> lends = lendService.getLendByBookId(bookId);
                showResult(lends);
            } catch (NumberFormatException ex) {
                resultArea.setText("请输入合法的图书ID\n");
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new MainFrame();
        });

        setVisible(true);
    }

    private void showResult(List<Lend> lends) {
        resultArea.setText("");
        if (lends.isEmpty()) {
            resultArea.append("没有找到记录\n");
            return;
        }
        for (Lend lend : lends) {
            resultArea.append("借阅ID: " + lend.getId() +
                    ", 读者ID: " + lend.getReaderId() +
                    ", 图书ID: " + lend.getBookId() +
                    ", 借出时间: " + lend.getLendDate() +
                    ", 归还时间: " + lend.getReturnDate() +
                    ", 是否归还: " + (lend.IsReturned() ? "是" : "否") + "\n");
        }
    }
}

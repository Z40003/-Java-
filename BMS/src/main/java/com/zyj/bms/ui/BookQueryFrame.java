package com.zyj.bms.ui;

import com.zyj.bms.model.Book;
import com.zyj.bms.service.BookService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class BookQueryFrame extends JFrame {
    private JTextField searchField;
    private JTextArea resultArea;
    private JComboBox<String> searchTypeBox;

    private BookService bookService = new BookService();

    public BookQueryFrame() {
        setTitle("图书查询");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout());
        searchTypeBox = new JComboBox<>(new String[]{"按ID", "按书名", "按作者"});
        searchField = new JTextField(15);
        JButton searchButton = new JButton("查询");
        JButton backButton = new JButton("返回");

        topPanel.add(searchTypeBox);
        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(backButton);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        searchButton.addActionListener((ActionEvent e) -> {
            String keyword = searchField.getText().trim();
            String type = (String) searchTypeBox.getSelectedItem();
            resultArea.setText("");
            if (type.equals("按ID")) {
                try {
                    long id = Long.parseLong(keyword);
                    Book book = bookService.getBookById(id);
                    if (book != null) resultArea.append(book.toString() + "\n");
                    else resultArea.append("未找到图书\n");
                } catch (NumberFormatException ex) {
                    resultArea.append("请输入有效的ID\n");
                }
            } else if (type.equals("按书名")) {
                Book book = bookService.getBookByTitle(keyword);
                if (book != null) resultArea.append(book.toString() + "\n");
                else resultArea.append("未找到图书\n");
            } else if (type.equals("按作者")) {
                List<Book> books = bookService.getBooksByAuthor(keyword);
                if (books.isEmpty()) resultArea.append("未找到图书\n");
                for (Book b : books) resultArea.append(b.toString() + "\n");
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new MainFrame(); // 确保你已经有这个主界面类
        });

        setVisible(true);
    }
}
package com.zyj.bms.service;

import java.util.List;

import com.zyj.bms.dao.BookDAO;
import com.zyj.bms.model.Book;

public class BookService {
	
	private BookDAO bookDAO = new BookDAO();
	
	// 添加一本书
	public void addBook(Book book) {
		bookDAO.save(book);
	}
	
	// 通过bookId查找书
	public Book getBookById(long bookId) {
		return bookDAO.findByBookId(bookId);
	}
	
	// 通过title书名查找书
	public Book getBookByTitle(String title) {
		return bookDAO.findByTitle(title);
	}
	
	// 通过author作者查找书
	public List<Book> getBooksByAuthor(String author) {
		return bookDAO.findByAuthor(author);
	}
	
	// 查找所有书
	public List<Book> getAllBooks() {
		return bookDAO.findAllBooks();
	}
	
	// 更新书籍信息
	public void updateBook(Book book) {
		bookDAO.update(book);
	}
	
	// 删除书籍信息
	public void deleteBook(Long bookId) {
		bookDAO.delete(bookId);
	}
}

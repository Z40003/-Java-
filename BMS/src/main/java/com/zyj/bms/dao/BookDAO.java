package com.zyj.bms.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.zyj.bms.model.Book;
import com.zyj.bms.utils.JdbcUtils;

public class BookDAO {

	// save a book
	public void save(Book book) {
		String sql = "INSERT INTO books(title, author, publisher, publishDate, classification, isbn, stock) VALUES (?, ?, ?, ?, ?, ?, ?)";
		try (Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setString(1, book.getTitle());
			pstmt.setString(2, book.getAuthor());
			pstmt.setString(3, book.getPublisher());
			pstmt.setDate(4, book.getPublishDate());
			pstmt.setString(5, book.getClassification());
			pstmt.setString(6, book.getIsbn());
			pstmt.setInt(7, book.getStock());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace(); 
		}
	}
	
	// 查询书籍代码重复 故封装为私有方法
	private Book mapResultSetToBook(ResultSet rs) throws SQLException {
		Book book = new Book();
		book.setBookId(rs.getLong("bookId"));
		book.setTitle(rs.getString("title"));
		book.setAuthor(rs.getString("author"));
		book.setPublisher(rs.getString("publisher"));
		book.setPublishDate(rs.getDate("publishDate"));
		book.setClassification(rs.getString("classification"));
		book.setIsbn(rs.getString("isbn"));
		book.setStock(rs.getInt("stock"));
		return book;
	}
	
	// Find a book by id
	public Book findByBookId(Long bookId) {
		String sql = "SELECT * FROM books WHERE bookId = ?";
		try (Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setLong(1, bookId);
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return mapResultSetToBook(rs);
			}
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace(); 
		}
		return null;
	}
	
	// Find a book by title
	public Book findByTitle(String title) {
		String sql = "SELECT * FROM books WHERE title = ?";
		try (Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setString(1, title);
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return mapResultSetToBook(rs);
			}
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace(); 
		}
		return null;
	}
	
	// Find books by author
	public List<Book> findByAuthor(String author) {
		List<Book> books = new ArrayList<>();
		String sql = "SELECT * FROM books WHERE author LIKE ?";
		try (Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setString(1, "%" + author + "%");
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				books.add(mapResultSetToBook(rs));
			}
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace(); 
		}
		return books;
	}
	
	// Find All Books
	public List<Book> findAllBooks() {
		List<Book> books = new ArrayList<>();
		String sql = "SELECT * FROM books";
		try (Connection conn = JdbcUtils.getConnection();
				Statement stmt = conn.createStatement()){
			ResultSet rs = stmt.executeQuery(sql);
			while(rs.next()) {
				books.add(mapResultSetToBook(rs));
			}
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace(); 
		}
		return books;
	}
	
	// Update a book
	public void update(Book book) {
		String sql = "UPDATE books SET title = ?, author = ?, publisher = ?, publishDate = ?, classification = ?, isbn = ?, stock = ? WHERE bookId = ?";
		try (Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setString(1, book.getTitle());
			pstmt.setString(2, book.getAuthor());
			pstmt.setString(3, book.getPublisher());
			pstmt.setDate(4, book.getPublishDate());
			pstmt.setString(5, book.getClassification());
			pstmt.setString(6, book.getIsbn());
			pstmt.setInt(7, book.getStock());
			pstmt.setLong(8, book.getBookId());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace(); 
		}
		
	}
		
	// Delete a book
	public void delete(Long bookId) {
		String sql = "DELETE FROM books WHERE bookId = ?";
		try (Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setLong(1, bookId);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace(); 
		}
	}
	
}

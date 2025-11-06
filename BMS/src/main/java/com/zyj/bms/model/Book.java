package com.zyj.bms.model;

import java.sql.Date;

public class Book {

	private long bookId;
	private String title;
	private String author;
	private String publisher;
	private Date publishDate;
	private String isbn;
	private String classification;
	private int stock;
	
	public void setBookId(long bookId) {
		this.bookId = bookId;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setAuthor(String author) {
		this.author = author;
	}
	
	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}
	
	public void setPublishDate(Date publishDate) {
		this.publishDate = publishDate;
	}
	
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	
	public void setClassification(String classification) {
		this.classification = classification;
	}
	
	public void setStock(int stock) {
		this.stock = stock;
	}
	
	public long getBookId() {
		return bookId;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public String getPublisher() {
		return publisher;
	}
	
	public Date getPublishDate() {
		return publishDate;
	}
	
	public String getIsbn() {
		return isbn;
	}
	
	public String getClassification() {
		return classification;
	}
	
	public int getStock() {
		return stock;
	}

//	@Override
//	public String toString() {
//		return "这本";
//	}

}

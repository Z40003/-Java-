package com.zyj.bms.model;

import java.sql.Timestamp;

public class Lend {

	private int id;
	private long readerId;
	private Timestamp lendDate;
	private Timestamp returnDate;
	private long bookId;
	private boolean isReturned;
//	private int lendNum;
//	private int bookNum;
		
	public void setId(int id) {
		this.id = id;
	}
	public void setBookId(long bookId) {
		this.bookId = bookId;
	}
	
	public void setReaderId(long readerId) {
		this.readerId = readerId;
	}
	
	public void setLendDate(Timestamp lendDate) {
		this.lendDate = lendDate;
	}
	
	public void setReturnDate(Timestamp returnDate) {
		this.returnDate = returnDate;
	}
	
	public void setIsReturned(boolean isReturned) {
		this.isReturned = isReturned;
	}
	
//	public void setLendNum(int lendNum) {
//		this.lendNum = lendNum;
//	}
	
	public int getId() {
		return id;
	}
	
	public long getBookId() {
		return bookId;
	}
	
	public long getReaderId() {
		return readerId;
	}
	
	public Timestamp getLendDate() {
		return lendDate;
	}
	
	public Timestamp getReturnDate() {
		return returnDate;
	}
	
	public boolean IsReturned() {
		return isReturned;
	}
	
//	public int getLendNum() {
//		return lendNum;
//	}
}

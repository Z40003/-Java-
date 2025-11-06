package com.zyj.bms.model;

public class Reader {
	
	private String username;
	private String telcode;
	private long readerId;
	private String password;
	
	public void setUserName(String username) {
		this.username = username;
	}
	
	public void setTelcode(String telcode) {
		this.telcode = telcode;
	}
	
	public void setReaderId(long readerId) {
		this.readerId = readerId;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getUserName() {
		return username;
	}
	
	public String getTelcode() {
		return telcode;
	}
	
	public long getReaderId() {
		return readerId;
	}
	
	public String getPassword() {
		return password;
	}
}

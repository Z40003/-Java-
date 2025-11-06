package com.zyj.bms.service;

import com.zyj.bms.dao.ReaderDao;
import com.zyj.bms.model.Reader;

public class ReaderService {

	private ReaderDao readerDao = new ReaderDao();
	
	public void register(Reader reader) {
		readerDao.register(reader);
	}
	
	public Reader login(String username, String password) {
		return readerDao.login(username, password);
	}
	
	public boolean resetPassword(String username, String password) {
		return readerDao.resetPassword(username, password);
	}
}

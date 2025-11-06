package com.zyj.bms.service;

import java.util.List;

import com.zyj.bms.dao.LendDao;
import com.zyj.bms.model.Lend;

public class LendService {

	private LendDao lendDao = new LendDao();
	
	public boolean lendBook(Long readerId, Long bookId) {
		return lendDao.lendBook(readerId, bookId);
	}
	
	public boolean returnBook(Long readerId, Long bookId) {
		return lendDao.returnBook(readerId, bookId);
	}
	
	public List<Lend> getLendByReaderId(Long readerId) {
		return lendDao.getLendByReader(readerId);
	}
	
	public List<Lend> getLendByBookId(Long bookId) {
		return lendDao.getLendByBook(bookId);
	}
}

package com.zyj.bms.service;

import com.zyj.bms.dao.AdminDao;
import com.zyj.bms.model.Admin;

public class AdminService {

	private AdminDao adminDao = new AdminDao();
	
	public void register(Admin admin) {
		adminDao.register(admin);
	}
	
	public Admin login(String username, String password) {
		return adminDao.login(username, password);
	}
	
	public boolean resetpwd(String username, String password) {
		return adminDao.resetPassword(username, password);
	}
}

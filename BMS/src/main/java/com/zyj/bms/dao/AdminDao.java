package com.zyj.bms.dao;

import java.sql.*;


import com.zyj.bms.model.Admin;
import com.zyj.bms.utils.JdbcUtils;

public class AdminDao {

	// 注册
	public void register(Admin admin) {
		String sql = "INSERT INTO admins(username, password) VALUES (?, ?)";
		try (Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setString(1, admin.getUsername());
			pstmt.setString(2, admin.getPassword());
			pstmt.executeUpdate();
		}catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	// 登录
	public Admin login(String username, String password) {
		String sql = "SELECT * FROM admins WHERE username = ? AND password = ?";
		try (Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setString(1, username);
			pstmt.setString(2, password);
			
			try (ResultSet rs = pstmt.executeQuery() ){
				if(rs.next()) {
					Admin admin = new Admin();
					admin.setAdminId(rs.getInt("adminId"));
					admin.setUsername(rs.getString("username"));
					admin.setPassword(rs.getString("password"));
					return admin;
				}
			} 
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return null;
	}
	
	// 重置密码
	public boolean resetPassword(String username, String password) {
		String sql = "UPDATE admins SET password = ? WHERE username = ?";
		try (Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setString(2, username);
			pstmt.setString(1, password);
			
			int rows = pstmt.executeUpdate(); // 修改成功rows为1
			return rows > 0;
			
		}catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return false;
	}
	
}

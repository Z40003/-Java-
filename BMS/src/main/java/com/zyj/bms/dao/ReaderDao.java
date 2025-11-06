package com.zyj.bms.dao;

import java.sql.*;

import com.zyj.bms.model.Reader;
import com.zyj.bms.utils.JdbcUtils;

public class ReaderDao {

	// 注册
	public void register(Reader reader) {
		String sql = "INSERT INTO readers(username, password) VALUES (?, ?)";
		try (Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setString(1, reader.getUserName());
			pstmt.setString(2, reader.getPassword());
			pstmt.executeUpdate();
		}catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	// 登录
	public Reader login(String username, String password) {
		String sql = "SELECT * FROM readers WHERE username = ? AND password = ?";
		try (Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setString(1, username);
			pstmt.setString(2, password);
			
			try (ResultSet rs = pstmt.executeQuery() ){
				if(rs.next()) {
					Reader reader = new Reader();
					reader.setReaderId(rs.getInt("readerId"));
					reader.setUserName(rs.getString("username"));
					reader.setPassword(rs.getString("password"));
					return reader;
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
		String sql = "UPDATE readers SET password = ? WHERE username = ?";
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

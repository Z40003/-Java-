package com.zyj.bms.utils;

import java.sql.*;

public class JdbcUtils {
	
	private static final String URL = "jdbc:mysql://localhost:3306/bmsdb";
	private static final String USER = "root";
	private static final String PWD = "160808";
	
	// 获取数据库连接
	public static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL, USER, PWD);
	}
	
	// 关闭数据库连接资源
	public static void close(ResultSet rs, Statement stmt, Connection conn) {
		try {
			if(rs != null) rs.close();  // 不为空时才可关闭，否则出现空指针异常
			if(stmt != null) stmt.close();
			if(conn != null) conn.close();
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
}

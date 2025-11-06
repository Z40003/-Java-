package com.zyj.bms.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.zyj.bms.model.Lend;
import com.zyj.bms.utils.JdbcUtils;

public class LendDao {

	public boolean lendBook(Long readerId, Long bookId) {
		String sql = "INSERT INTO lends(readerId, bookId, lendDate, isReturned) VALUES (?, ?, ?, ?)";
		try(Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setLong(1, readerId);
			pstmt.setLong(2, bookId);
			pstmt.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
			pstmt.setBoolean(4, false);
			
			int rows = pstmt.executeUpdate();
			return rows > 0;
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return false;
	}
	
	public boolean returnBook(Long readerId, Long bookId) {
		String sql = "UPDATE lends SET returnDate = NOW(), isReturned = true WHERE readerId = ? AND bookId = ? AND isReturned = false";
		try(Connection conn = JdbcUtils.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setLong(1, readerId);
			pstmt.setLong(2, bookId);
			
			int rows = pstmt.executeUpdate();
			return rows > 0;
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return false;
	}
	
	// 查阅借阅信息代码大量重复 故封装私有方法
	private Lend mapResultSetToLend(ResultSet rs) throws SQLException{
		
		Lend lend = new Lend();
		lend.setId(rs.getInt("id"));
		lend.setReaderId(rs.getLong("readerId"));
		lend.setBookId(rs.getLong("bookId"));
		lend.setLendDate(rs.getTimestamp("lendDate"));
		lend.setReturnDate(rs.getTimestamp("returnDate"));
		lend.setIsReturned(rs.getBoolean("isReturned"));
		return lend;
	}
	
	public List<Lend> getLendByReader(Long readerId) {
		List<Lend> list = new ArrayList<>();
		String sql = "SELECT * FROM lends WHERE readerId = ?";
		try (Connection conn = JdbcUtils.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setLong(1, readerId);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				list.add(mapResultSetToLend(rs));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public List<Lend> getLendByBook(Long bookId) {
		List<Lend> list = new ArrayList<>();
		String sql = "SELECT * FROM lends WHERE bookId = ?";
		try (Connection conn = JdbcUtils.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setLong(1, bookId);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				list.add(mapResultSetToLend(rs));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}

package com.exception;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestCheckDemo1 {
	
	private static final String URL = "jdbc:mysql://localhost:3306/batch76";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "Vijayendra@27";

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		
		Statement statement = connection.createStatement();
		
		String sql = "SELECT * FROM emp";
		ResultSet rs = statement.executeQuery(sql);
		
		while(rs.next()) {
			System.out.print(rs.getInt(1)+ " | ");
			System.out.print(rs.getString(2));
			System.out.println();
			
		}
			
		
	}

}

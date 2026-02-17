package com.coforge.DMLOperations;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.ResultSet;

public class JDBC_Examples {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/selenium_testdata";
	static final String USER="root";
	static final String PASS ="root";
	static final String QUERY= "Select book_no,title,sub_code,author from book_detl";
	
			

	public static void main(String[] args) throws SQLException {
		try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
					Statement stmt = conn.createStatement();
				    ResultSet rs = stmt.executeQuery(QUERY);){
			while (rs.next()) {
				System.out.println("Bno: " + rs.getString("book_no"));
				System.out.println("tit: " + rs.getString("title"));
				System.out.println("scode: " + rs.getString("sub_code"));
				System.out.println("aut: " + rs.getString("author"));
				
			}
		}
				
				
		

	}

}

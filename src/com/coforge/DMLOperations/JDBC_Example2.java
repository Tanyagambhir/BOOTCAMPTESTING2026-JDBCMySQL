package com.coforge.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBC_Example2 {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/selenium_testdata";
	static final String USER="root";
	static final String PASS ="root";
	static final String QUERY= "Select stu_code,name,dept_code,fine from stu_detl";
	

	public static void main(String[] args) throws Exception {
		try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
				Statement stmt = conn.createStatement();
			    ResultSet rs = stmt.executeQuery(QUERY);){
		while (rs.next()) {
			System.out.println("stuCode: " + rs.getString("stu_code"));
			System.out.println("name: " + rs.getString("name"));
			System.out.println("dcode: " + rs.getString("dept_code"));
			System.out.println("fine: " + rs.getString("fine"));
			
		}
	}

	}

}

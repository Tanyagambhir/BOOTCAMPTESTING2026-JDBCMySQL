package com.coforge.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class concat_function_in_sql {

	public static void main(String[] args) throws SQLException {
		Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/selenium_testdata","root","root");
		Statement stmt = con.createStatement();
		
		        // Query 1
		        System.out.println("\n--- Concat By DEPT=10 ---");
		        ResultSet rs1 = stmt.executeQuery("select concat(ename, job) as name_job from emp where deptno = 10");
		        while (rs1.next()) {
		            System.out.println(rs1.getString("name_job"));
		        }

		        // Query 2
		        System.out.println("\n--- Concat By DEPT=20 ---");
		        ResultSet rs2 = stmt.executeQuery("select concat(ename, job) as name_job from emp where deptno = 20");
		        while (rs2.next()) {
		            System.out.println(rs2.getString("name_job"));
		        }

		        // Query 3
		        System.out.println("\n--- Concat By DEPT=30 ---");
		        ResultSet rs3 = stmt.executeQuery("select concat(ename, job) as name_job from emp where deptno = 30");
		        while (rs3.next()) {
		            System.out.println(rs3.getString("name_job"));
		        }

		        con.close();
		    }
	}


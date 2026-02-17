package com.coforge.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class distinct_clause_demo {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/selenium_testdata";
	static final String USER="root";
	static final String PASS ="root";
	static final String QUERY= "Select distinct job,DEPTNO from emp";


public static void main(String[] args) throws Exception {
	try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
			Statement stmt = conn.createStatement();
		    ResultSet rs = stmt.executeQuery(QUERY);){
	while (rs.next()) {
		System.out.println("job: " + rs.getString("JOB"));
		System.out.println("N: " + rs.getString("DEPTNO"));
		
}}}}

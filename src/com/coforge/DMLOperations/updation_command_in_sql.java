package com.coforge.DMLOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class updation_command_in_sql {
	public static void main(String[] args) throws Exception {
		Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/selenium_testdata","root","root");
		
		Statement stamt = con.createStatement();
		String s = "UPDATE book_detl SET AUTHOR = 'TESTING' WHERE author = 'raman' ";
		stamt.execute(s);
		con.close();
		
		System.out.println("Statement Executed : Update value successfully");
		
		

}
}
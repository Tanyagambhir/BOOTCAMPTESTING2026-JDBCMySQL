package com.coforge.DMLOperations;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement; 


public class CRUD_operations_Dmlcommands {

	public static void main(String[] args) throws SQLException {
		Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/AUTOMATIONTESTING","root","root");
		
		Statement stamt = con.createStatement();
		String s ="INSERT INTO userdata values('sonu','sharma','8887775551','sonusharma11@gmail.com','tcs') , "
				+ "('jassi','singh','8887775551','jassisingh@gmail.com','tcs'),"
				+ "('prabh','singh','8800822951','pjno11@gmail.com','wipro'),"
				+ "('abhishek','singh','880777951','abhi111@gmail.com','tcs'),"
				+ "('tanya','singh','8878787951','ts@gmail.com','wipro')";
		stamt.execute(s);
		
		con.close();
		System.out.println("Statement executed : inserted value successfully");
	}

}

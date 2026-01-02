package com.JDBC.CRUD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DML_query{
	
	public static void main(String[] args) throws SQLException{
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/new","root","cfg@1234");
		Statement stmnt=conn.createStatement();
		String rs="insert into book_detl values(5,'Selenium','Test','RC','CFG','S','1992',350.0000)";
		stmnt.execute(rs);
		conn.close();
		System.out.println("successfully executed");
		
	}
}

package com.JDBC.CRUD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionString {
	static final String DB_URL="jdbc:mysql://localhost:3306/new";
	static final String USER="root";
	static final String PASS="cfg@1234";
	static final String QUERY="select * from book_detl;";
	
	public static void main(String[] args){
		try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
		Statement stmnt=conn.createStatement();
		ResultSet rs=stmnt.executeQuery(QUERY);){

			while(rs.next()) {
				System.out.print("Book_no is: ");
				System.out.print(rs.getString("book_no"));
				
				System.out.print(", Title is: ");
				System.out.print(rs.getString("title"));
				
				System.out.print(", sub_code is: ");
				System.out.print(rs.getString("sub_code"));
				
				System.out.print(", author is: ");
				System.out.println(rs.getString("author"));
			}
		}
		catch(SQLException e){
			e.printStackTrace();
		}
	}
}


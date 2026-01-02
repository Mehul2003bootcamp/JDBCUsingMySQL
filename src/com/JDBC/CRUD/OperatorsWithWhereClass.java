package com.JDBC.CRUD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class OperatorsWithWhereClass {
	public static void main(String[] args) throws Exception {
		//1. Create Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/new","root","cfg@1234") ;
		//2. Create and execute statement	
		Statement stmt =conn.createStatement();
		 String query= "select * from book_detl where price>300";
//			stmt.execute(s);
			ResultSet rs = stmt.executeQuery(query);
			while(rs.next()) {
				System.out.print("Bno: "+rs.getString("book_no"));
				System.out.print(" tit: "+rs.getString("title"));
				System.out.print(" scode: "+rs.getString("sub_code"));
				System.out.print(" aut: "+rs.getString("author"));
				System.out.print(" pub: "+rs.getString("publisher"));
				System.out.print(" stats: "+rs.getString("status"));
				System.out.print(" yop: "+rs.getString("yop"));
				System.out.println(" price: "+rs.getString("price"));
			}
	}
}

package com.JDBC.CRUD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DistinctColumns {
	static final String DB_URL="jdbc:mysql://localhost:3306/new";
	static final String USER="root";
	static final String PASS="cfg@1234";
	static final String QUERY="select distinct(job) from emp;";
	
	public static void main(String[] args){
		try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
		Statement stmnt=conn.createStatement();
		ResultSet rs=stmnt.executeQuery(QUERY);){

			while(rs.next()) {
				System.out.print("");
				System.out.println(rs.getString("job"));
				
			}
		}
		catch(SQLException e){
			e.printStackTrace();
		}
	}
}

package com.JDBC.CRUD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class OrderBy {
	
	static final String DB_URL="jdbc:mysql://localhost:3306/new";
	static final String USER="root";
	static final String PASS="cfg@1234";
	static final String QUERY="select * from emp order by ename;";
	
	public static void main(String[] args){
		try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
		Statement stmnt=conn.createStatement();
		ResultSet rs=stmnt.executeQuery(QUERY);){

			while(rs.next()) {
				System.out.print("Emp_no is: ");
				System.out.print(rs.getString("EMPNO"));
				
				System.out.print(", ENAME is: ");
				System.out.print(rs.getString("ENAME"));
				
				System.out.print(", JOB is: ");
				System.out.print(rs.getString("JOB"));
				
				System.out.print(", MGR is: ");
				System.out.print(rs.getString("MGR"));
				
				System.out.print(", HIREDATE is: ");
				System.out.print(rs.getString("HIREDATE"));
				
				System.out.print(", SAL is: ");
				System.out.print(rs.getString("SAL"));
				
				System.out.print(", COMM is: ");
				System.out.print(rs.getString("COMM"));
				
				System.out.print(", DEPTNO is: ");
				System.out.println(rs.getString("DEPTNO"));
			}
		}
		catch(SQLException e){
			e.printStackTrace();
		}
	}
}

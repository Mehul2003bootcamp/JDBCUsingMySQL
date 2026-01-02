package com.JDBC.CRUD;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import au.com.bytecode.opencsv.CSVReader;

public class NewEntires {
	public static void main(String[] args) throws SQLException, Exception{
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/new","root","cfg@1234");
		Statement stmnt=conn.createStatement();

			CSVReader reader =new CSVReader (new FileReader("D://OneDrive - Coforge Limited//Documents//newEntries.csv"));
			String[] csvCell;
			while((csvCell =reader.readNext())!=null){
				String book_no =csvCell[0];
				String title =csvCell[1];
				String sub_code =csvCell[2];
				String author =csvCell[3];
				String publisher =csvCell[4];
				String status =csvCell[5];
				String yop =csvCell[6];
				String price =csvCell[7];
				
//				System.out.println(sub_code);
//				System.out.println();
				String rs1 = String.format(
				    "INSERT INTO book_detl (book_no,title , sub_code,author, publisher,status, yop, price) " +
				    "VALUES (%s, '%s', '%s', '%s', '%s', '%s', %s, %s)",
				    book_no, title.replace("'", "''"), sub_code.replace("'", "''"),
				    author.replace("'", "''"), publisher.replace("'", "''"),
				    status.replace("'", "''"), yop, price);
				
				stmnt.execute(rs1);
			}
		
		
		conn.close();
		System.out.println("successfully executed");
		
	}
}

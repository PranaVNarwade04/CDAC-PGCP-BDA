package com.cdac;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class PreparedStatementExample
{

	public static void main(String[] args) throws ClassNotFoundException, SQLException 
	{
	
		Class.forName("com.mysql.cj.jdbc.Driver");
	   
		Connection con =	DriverManager.getConnection("jdbc:mysql://localhost:3306/dbda","root","cdacacts");
	    
		String q = "select * from emp where deptno = ?";
	    				
		PreparedStatement pmt=   con.prepareStatement(q);
	    
		Scanner s = new Scanner(System.in);
		System.out.println("enter the dept no ");
		
		int dno = s.nextInt();
		pmt.setInt(1, dno);
		ResultSet rs=    pmt.executeQuery();
//		while(rs.next())
//		{
//			System.out.println(rs.getInt(1) + rs.getString(2)+ rs.getInt(6));
//		}
	   System.out.println(rs);
		
	
	
		
		
		
		
		
		
		
		
		
		
		
	    
		
		
	}
}

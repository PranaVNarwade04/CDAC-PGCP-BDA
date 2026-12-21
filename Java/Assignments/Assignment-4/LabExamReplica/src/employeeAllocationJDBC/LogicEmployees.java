package employeeAllocationJDBC;

import java.util.*;
import java.sql.*;

public class LogicEmployees
{
	Scanner sc = new Scanner(System.in);
	
	public void addEmployee() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc?useSSL=false&allowPublicKeyRetrieval=true", "root", "");
	   
		System.out.println("---------------------------------------------Adding Employee-------------------------------");
		String q1="INSERT INTO EMP VALUES(?,?,?,?,?)";
		
		PreparedStatement ps = con.prepareStatement(q1);
		
		System.out.println("Enter the Employee Id     : ");
		int id=sc.nextInt();
		ps.setInt(1, id);
		
		System.out.println("Enter the Employee Name   : ");
		String name=sc.next();
		ps.setString(2,name);
		
		System.out.println("Enter the Project Name    : ");
		String Pname=sc.next();
		ps.setString(3,Pname);
		
		System.out.println("Enter hours allocated     : ");
		int hours=sc.nextInt();
		ps.setInt(4,hours);
		
		System.out.println("Enter the Employee status : ");
		System.out.println("Active or Completed ONLY ");
		String status=sc.next();
		ps.setString(5,status);
		
		int rs= ps.executeUpdate();
		
		System.out.println("Employee with ID: "+id+" Added SUCCESSFULLY!");
		EmployeeMain.line();
	}
	
	public void viewEmployee() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc?useSSL=false&allowPublicKeyRetrieval=true", "root", "cdacacts");
	   
		System.out.println("---------------------------------------------VIEWING ALL Employee-------------------------------");
		String q1="SELECT * FROM EMP";
		
		PreparedStatement ps = con.prepareStatement(q1);
		ResultSet rs= ps.executeQuery();
		
		while(rs.next())
		{
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
		}
	}
	
	public void viewByID() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc?useSSL=false&allowPublicKeyRetrieval=true", "root", "cdacacts");
	   
		System.out.println("---------------------------------------------VIEWING ALL Employee-------------------------------");
		String q1="SELECT * FROM EMP where ID=?";
		
		PreparedStatement ps = con.prepareStatement(q1);
		
		System.out.println("Enter the Employee Id     : ");
		int id=sc.nextInt();
		ps.setInt(1, id);
		
		ResultSet rs= ps.executeQuery();
		while(rs.next())
		{
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
		}
	}
	
	public void UPDATE() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc?useSSL=false&allowPublicKeyRetrieval=true", "root", "cdacacts");
	   
		System.out.println("--------------------------------------------UPDATE Employee-------------------------------");
		String q1="UPDATE EMP SET status=? WHERE ID=?";
		
		PreparedStatement ps = con.prepareStatement(q1);
		
		System.out.println("Enter the Updated Employee status : ");
		System.out.println("Active or Completed ONLY ");
		String status=sc.next();
		ps.setString(1,status);
		
		System.out.println("Enter the Employee Id     : ");
		int id=sc.nextInt();
		ps.setInt(2, id);
		
		int rs= ps.executeUpdate();
		System.out.println("Employee with ID: "+id+" STATUS UPDATED to: "+status+" SUCCESSFULLY!");
		EmployeeMain.line();
	}
	
	public void DELETE() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc?useSSL=false&allowPublicKeyRetrieval=true", "root", "cdacacts");
	   
		System.out.println("---------------------------------------------DELETE Employee-------------------------------");
		String q1="DELETE FROM EMP WHERE id=?";
		
		PreparedStatement ps = con.prepareStatement(q1);
		
		System.out.println("Enter the Employee Id     : ");
		int id=sc.nextInt();
		ps.setInt(1, id);
		
		int rs= ps.executeUpdate();
		System.out.println("Employee with ID: "+id+" Deleted!");
		EmployeeMain.line();
	}
	
	public void generateReport() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc?useSSL=false&allowPublicKeyRetrieval=true", "root", "cdacacts");
	  
		System.out.println("---------------------------------------------Generating Query Employee-------------------------------");
		String q1="SELECT sum(hours)FROM EMP GROUP BY(Pname) Having STATUS='Active'";
		
		PreparedStatement ps = con.prepareStatement(q1);	
		ResultSet rs= ps.executeQuery();
		
		while(rs.next())
		{
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
		}
		
		System.out.println("Report Generated!");
		EmployeeMain.line();
	}
}
//---------------------------------------------------------------------------------------------------------------------------------------

/*
Question 2: JDBC – Employee Project Allocation System (20 Marks)
Topic: PreparedStatement CRUD + Business Logic (Menu-Driven with Scanner)

1. Database Setup (Assume this exists):
Table project_allocation in your dbda database:(alloc_id INT PRIMARY KEY, emp_name VARCHAR(50), project_name VARCHAR(50), hours_allocated INT, status VARCHAR(20)) (Status values: "Active" or "Completed")

2. Java Application (ProjectManager.java) Menu (4 Marks):

Establish your standard CDAC JDBC connection.

Create a while(true) menu: Allocate Project, Update Hours, Release Allocation, Find by ID, Generate Report, Exit.

3. CRUD Operations (10 Marks):

Allocate Project (INSERT): Prompt for all 5 details. Insert into the database. Check if alloc_id exists (handle duplicate PK exception gracefully or verify beforehand).

Update Hours (UPDATE): Prompt for alloc_id and a new hours_allocated. Update it using PreparedStatement. Print success or "Not Found".

Release Allocation (DELETE): Prompt for alloc_id. Delete the record.

Find by ID (SELECT): Prompt for alloc_id. Display the complete row if found, else print "Not Found".

4. Business Logic Report (6 Marks):

Method generateAllocationReport(): Write a SELECT * query and use the ResultSet to calculate and print:

The total sum of hours_allocated across only the projects with the status "Active".

The emp_name and project_name of the allocation with the highest number of hours (regardless of status).
*/
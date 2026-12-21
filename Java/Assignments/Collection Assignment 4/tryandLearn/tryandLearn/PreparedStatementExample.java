package tryandLearn;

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
		Connection con =	DriverManager.getConnection("jdbc:mysql://localhost:3306/empdb","root","cdacacts");
	    
		String q = "select * from emp where deptno = ?";
		PreparedStatement pmt=   con.prepareStatement(q);
	    
		Scanner s = new Scanner(System.in);
		System.out.println("enter the dept no: ");
		int dno = s.nextInt();
		
		pmt.setInt(1, dno);
		ResultSet rs=    pmt.executeQuery();
		while(rs.next())
		{
			System.out.println(rs.getInt(1) + rs.getString(2)+ rs.getInt(6));
		}
	   
	   
	   //update query
	   
	   String q1  = "update emp set sal = ? where empno = ?";
	   PreparedStatement pmt1=   con.prepareStatement(q1);
	   
	   System.out.println("Enter tne salary ");
	   float salary = s.nextFloat();
	   s.nextLine();
	   
	   System.out.println("Enter the Employee Number");
	   int EmpNumber = s.nextInt();
	   
	   pmt1.setFloat(1, salary);
	   pmt1.setInt(2, EmpNumber);
	   
       pmt1.executeUpdate();
//       System.out.println(rows + " record updated");
	   
	   //delete
       
//       String q2 = "delete from emp where empno = ?";
//       
//	   PreparedStatement pmt2=   con.prepareStatement(q2);
//		System.out.println("enter the dept no ");
		

	}
}
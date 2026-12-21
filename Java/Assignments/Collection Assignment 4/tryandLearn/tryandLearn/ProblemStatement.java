package tryandLearn;
import java.sql.*;
import java.util.Scanner;

public class ProblemStatement
{
	public static void line()
	{
		System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException
	{
		Scanner s = new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "cdacacts");
		
		boolean run=true;
//		String createQuery ="Create TABLE emp1(EMPNO INT PRIMARY KEY, ENAME VARCHAR(20), JOB VARCHAR(20), SAL INT, DEPTNO INT)";
//		PreparedStatement pmt = con.prepareStatement(createQuery);
//		pmt.executeUpdate();
		String q;
		
		
		System.out.println("-------------------------------------------------------------EMP Table----------------------------------------------------------------------------------------------- ");
		
		while(run)
		{
		
			line();
			System.out.println("1.Add New Employee    : ");
			System.out.println("2.View All            : ");
			System.out.println("3.Search by DEPT      : ");
			System.out.println("4.Update Sal by EmpNO : ");
			System.out.println("5.Delete by EmpNo     : ");
			System.out.println("6.EXIT");
			line();
			
			System.out.println("Enter Your Choice     : ");
			int choice= s.nextInt();
			line();
			
			switch(choice)
			{
			case 1:
				{
					System.out.println("--------------------------------------------------------------------------------------------Adding EMPLOYEE Data--------------------------------------------------------------------------------------------");
					
					q="INSERT into emp1 VALUES(?,?,?,?,?)";
					PreparedStatement pm = con.prepareStatement(q);
					
					System.out.println("Enter EMP NO : ");
					int empno = s.nextInt();
					
					System.out.println("Enter EMP NAME : ");
					String ename=s.next();
					
					System.out.println("Enter JOB : ");
					String job=s.next();
					
					System.out.println("Enter Salary : ");
					int sal = s.nextInt();
					
					System.out.println("Enter Dept No : ");
					int deptno=s.nextInt();
					
					pm.setInt(1,empno);
					pm.setString(2, ename);
					pm.setString(3, job);
					pm.setInt(4,sal);
					pm.setInt(5,deptno);
					
					pm.executeUpdate(); 
					System.out.println("Employee with EMP NO: "+empno+" ADDED to Table SUCCESSFULLY!");
					line();
					break;
				}
			case 2:
				{
					System.out.println("--------------------------------------------------------------------------------------------VIEWING EMPLOYEE Data--------------------------------------------------------------------------------------------");
					
					q="SELECT * FROM emp1";
					PreparedStatement pm = con.prepareStatement(q);
					ResultSet rs2=pm.executeQuery();
					
					while(rs2.next()) 
					{
					    System.out.println(rs2.getInt(1) + " " + rs2.getString(2) + " " + rs2.getString(3) + " " + rs2.getInt(4) + " " + rs2.getInt(5));
					}
					break;
				}
			case 3:
				{
					System.out.println("--------------------------------------------------------------------------------------------SEARCH EMPLOYEE Data--------------------------------------------------------------------------------------------");
					q="SELECT * FROM emp1 WHERE EMPNO=?";
					PreparedStatement pm = con.prepareStatement(q);
					
					System.out.println("Enter the Emp No to Search: ");
					int empno=s.nextInt();
					
					pm.setInt(1, empno);
					ResultSet rs2=pm.executeQuery();
					
					while(rs2.next())
					{
						System.out.println(rs2.getInt(1) + " " + rs2.getString(2) + " " + rs2.getString(3) + " " + rs2.getInt(4) + " " + rs2.getInt(5));
					}
					line();
					break;
				}
			case 4:
				{
					System.out.println("--------------------------------------------------------------------------------------------UPDATE EMPLOYEE Data--------------------------------------------------------------------------------------------");
					q="UPDATE emp1 SET SAL=? WHERE EMPNO=?";
					PreparedStatement pm = con.prepareStatement(q);
					
					System.out.println("Enter the Emp No to UPDATE : ");
					int empno=s.nextInt();
					
					System.out.println("Enter the  Updated Salary : ");
					int sal=s.nextInt();
					
					pm.setInt(2, empno);
					pm.setInt(1, sal);
					
					int rs2 = pm.executeUpdate();
					System.out.println("Salary of Employee with EMPNO: "+empno+" updated to: "+sal+" SUCCESSFULLY! ");
					line();
					break;
				}
			case 5:
				{
					System.out.println("--------------------------------------------------------------------------------------------DELETE EMPLOYEE Data--------------------------------------------------------------------------------------------");
					q="DELETE from emp1 WHERE EMPNO=?";
					PreparedStatement pm = con.prepareStatement(q);
					
					System.out.println("Enter the EmpNo to Delete : ");
					int empno=s.nextInt();
					
					pm.setInt(1, empno);
					int rs2 = pm.executeUpdate();
					
					System.out.println("Salary of Employee with EMPNO: "+empno+" DELETED SUCCESSFULLY......! ");
					line();
					break;
					
				}
			case 6:
				{
					System.out.println("=================================================================================================EXITING===========================================================================================");
					run = false;
					break;
				}
			default:
				{
					System.out.println("Wrong Input Try Again...");
					line();
					break;
				}
			}
		}
	
	}

}


//---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

//Problem Statement: Employee Database Manager
//Create a menu-driven Java JDBC application using PreparedStatement to manage the EMP table. Implement the following operations:
//
//Add Employee (CREATE):
//Prompt the user to enter EMPNO, ENAME, JOB, SAL, and DEPTNO. Insert this new record into the database.
//
//View by Department (READ):
//Prompt the user for a EMPNO. Retrieve and print the EMPNO, ENAME, JOB, and SAL of all employees in that department.
//
//Give a Raise (UPDATE):
//Prompt the user for an EMPNO and a new SAL value. Update that specific employee's salary in the database.
//
//Remove Employee (DELETE):
//Prompt the user for an EMPNO and permanently delete their record from the table.
//
//Exit:
//Safely close the Scanner and database Connection.
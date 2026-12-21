package employeeAllocationJDBC;
import java.util.*;
import java.sql.*;

public class EmployeeMain
{
	public static void line()
	{
		System.out.println("--------------------------------------------------------------------------------------------------------------------");
	}
	
	public static void main(String[] args) throws SQLException, ClassNotFoundException
	{
		Scanner s = new Scanner(System.in);
		LogicEmployees e = new LogicEmployees();
	   	boolean run=true;
	   	
	   	while(run)
	   	{
	   		System.out.println("===================MENU==================");
	   		System.out.println("1.ADD Employee :");
	   		System.out.println("2.View All Employees   :");
	   		System.out.println("3.View Employees by ID :");
	   		System.out.println("4.Update Employee Status by ID :");
	   		System.out.println("5.Delete Employee by ID :");
	   		System.out.println("6.EXIT                  :");
	   		line();
	   		
	   		System.out.println("Enter your Choice to perform Operation: ");
	   		int choice=s.nextInt();
	   		
	   		switch(choice)
	   		{
	   			case 1:
	   				e.addEmployee();
	   				break;
	   			case 2:
	   				e.viewEmployee();
	   				break;
	   			case 3:
	   				e.viewByID();
	   				break;
	   			case 4:
	   				e.UPDATE();
	   				break;
	   			case 5:
	   				e.DELETE();
	   				break;
	   			case 6:
	   				e.generateReport();
	   				break;
	   			case 7:
	   				System.out.println("====================================================================EXITING====================================================================");
	   				run=false;
	   				break;
	   			default:
	   				System.out.println("WRONG INPUT! TRY AGAIN");
	   		}
	   	}
	}
}

package hashMap;

import java.util.*;

public class EmpMain
{

	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		EmployeeMethod em= new EmployeeMethod();
		boolean run=true;
		
		HashMap<Integer,EmployeeBase> hm=em.createMap();
		
		while(run)
		{
			System.out.println("-----------------------------------------------------------EMPLOYEE MANAGEMENT SYSTEM---------------------------------------------------------");
			System.out.println("1.Add Employee");
			System.out.println("2.View All Employees");
			System.out.println("3.Search Employee with ID");
			System.out.println("4.Update Employee's Sal with ID");
			System.out.println("5.Delete Employee with ID ");
			System.out.println("6.Find If Employee Exists");
			System.out.println("7.Exit");
			System.out.println("Enter Your Choice: ");
			int choice=sc.nextInt();
		
			EmployeeMethod.line();
			
			switch(choice)
			{
				case 1:
				{
					em.addEmployee(hm);
					break;
				}
				
				case 2:
				{
					em.displayAll(hm);
					break;
				}
				case 3:
				{
					em.searchbyID(hm);
					break;
				}
				case 4:
				{
					em.updatebyID(hm);
					break;
				}
				case 5:
				{
					em.deleteEmployee(hm);
					break;
				}
				case 6:
				{
					System.out.println("Enter the Employee ID to Check its Existance : ");
					int id= sc.nextInt();
					em.isExist(hm, id);
					break;
				}
				case 7:
				{
					System.out.println("==================================================================================EXITING=================================================================================");
					run=false;
					sc.close();
					break;
				}
				default:
				{
					System.out.println("Enter Valid CHoice: ");
					EmployeeMethod.line();
				}
			}
		
		}
	}		
}

package hashMap;
import java.util.*;

public class EmployeeMethod 
{
	Scanner s= new Scanner(System.in);
	
	public static void line()
	{
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
	
	public HashMap<Integer,EmployeeBase> createMap()
	{
		HashMap<Integer,EmployeeBase> hm=new HashMap<>();
		
		
		System.out.println("HashMap Created...!");
		line();
		return hm;
		
	}
	
	public void addEmployee(HashMap<Integer,EmployeeBase> hm)
	{
		System.out.println("<-----------------------------------------------------------Enter Employee Details----------------------------------------------------------->");
		
		System.out.println("Enter the Employee ID : ");
		int id= s.nextInt();
		
		System.out.println("Enter the Employee Name : ");
		String name=s.next();
		
		System.out.println("Enter the Employee Department : ");
		String dept= s.next();
		
		System.out.println("Enter the Employee Salary: ");
		double sal=s.nextDouble();
		
		EmployeeBase emp=new EmployeeBase(id,name,dept,sal);
		hm.put(id, emp);
		System.out.println("Employee with Emp ID: "+id+" ADDED Successfully!");
		line();
	}
	
	public void displayAll(HashMap<Integer,EmployeeBase> hm)
	{
		for(Map.Entry<Integer,EmployeeBase>h:hm.entrySet())
		{
			h.getValue().displayDetails();
		}
		line();
	}
	
	public void searchbyID(HashMap<Integer,EmployeeBase> hm)
	{
		System.out.println("Enter the Employee ID to Search : ");
		int id= s.nextInt();
		boolean flag=false;
		
		for(Map.Entry<Integer,EmployeeBase>h:hm.entrySet())
		{
			if(h.getKey()==id)
			{
				h.getValue().displayDetails();
				flag=true;
			}
		}
		
		if(!flag)
		{
			System.out.println("ID: "+id+" NOT FOUND!");
		}
		line();
	}
	
	public void updatebyID(HashMap<Integer,EmployeeBase> hm)
	{
		System.out.println("Enter the Employee ID to Update : ");
		int id= s.nextInt();

		if(hm.containsKey(id))
		{
			System.out.println("Enter New Employee Salary to Update: ");
			double sal=s.nextDouble();
			
			EmployeeBase emp=hm.get(id);
			double oldSal=emp.eSal;
			
			emp.eSal=sal;
			
			System.out.println("Salary of Employee with ID: "+id+" updated from: "+oldSal+" to: "+sal);
		}
	
		else
		{
			System.out.println("ID: "+id+" NOT FOUND!");
		}
		line();
	}
	
	public void deleteEmployee(HashMap<Integer,EmployeeBase> hm)
	{
		System.out.println("Enter the Employee ID to Update : ");
		int id= s.nextInt();
		
		if(isExist(hm,id))
		{
			try
			{
				System.out.println("Are you sure to delete it? Enter True/true to Confirm : ");
				boolean flag=s.nextBoolean();
				
				if(flag)
				{
					hm.remove(id);
					System.out.println("Employee with id: "+id+" Deleted SUCCESSFULLY!");
				}
				else
				{
					System.out.println("Employee Not Deleted");
				}
			}
			catch(InputMismatchException i)
			{
				System.out.println("Employee Not Deleted");
			}
			catch(Exception e)
			{
				System.out.println("Something Went WRONG! Employee Not Deleted");
			}
			line();
		}
	}
	
	
	public boolean isExist(HashMap<Integer,EmployeeBase> hm,int id)
	{		
		if(hm.containsKey(id))
		{
			boolean flag=false;
			System.out.println("Employee with ID: "+id+" FOUND! ");
			line();
			return true;
		}
		else
		{
			System.out.println("Employee with ID: "+id+" FOUND! ");
			line();
			return false;
		}
	}
}


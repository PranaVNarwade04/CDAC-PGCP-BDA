package employeeRecord;
import java.util.*;

public class LogicEmployee
{
	// Creating Object of Scanner Class
	Scanner s = new Scanner(System.in);
	
	// adding Data
	public HashMap<Integer,Employee> createMap()
	{
		// Declearing Hashmap with Integer key and Employee object as Value
		HashMap<Integer,Employee> hm = new HashMap<>();
		
		// Creating Objects of Employee Class
		Employee e1 = new Employee(1001,"Pranav","RnD",50000);
		Employee e2 = new Employee(1002,"Nikhil","HR",60000);
		Employee e3 = new Employee(1003,"Aslam","IT",90000);
		
		hm.put(e1.ID,e1);
		hm.put(e2.ID,e2);
		hm.put(e3.ID,e3);
		
		return hm;
	}
	
//---------------------------------------------------------------------------------------------------------------------------------	
	
	// Display Data
	public void displayDetails(HashMap<Integer,Employee> hm)
	{
		System.out.println("------------------------------------Displaying Details----------------------");
		for (Map.Entry<Integer, Employee> h:hm.entrySet())
		{
			h.getValue().displayDetials();
		}
	}
	
//---------------------------------------------------------------------------------------------------------------------------------
	
	// Search by id
	public void searchByID(int id,HashMap<Integer,Employee> hm) 
	{
		for(Map.Entry<Integer,Employee> h:hm.entrySet())
		{
			if(h.getValue().ID==id)
			{
				h.getValue().displayDetials();
			}
		}
	}
	
//---------------------------------------------------------------------------------------------------------------------------------
	
	// Update Salary of Employee by ID
	public void updateSalary(int id,HashMap<Integer,Employee> hm)
	{
		System.out.println("Enter the Updated Salary of Employee: ");
		int newSal = s.nextInt();
		
		for(Map.Entry<Integer,Employee>h:hm.entrySet())
		{
			if(h.getValue().ID==id)
			{
				h.getValue().salary=newSal;
				System.out.println("Employee with ID: "+id+ " Salary Updated to: "+newSal+" SuccessFully !");
			}
		}
	}
	
//---------------------------------------------------------------------------------------------------------------------------------
	
	// Deleting Employee with id
	public void deleteEmployee(int id,HashMap<Integer,Employee> hm)
	{
		// This method already finds id no need to iterate
		hm.remove(id);
		System.out.println("Employee with ID: "+id+ " Deleted SuccessFully !");
	}
	
//---------------------------------------------------------------------------------------------------------------------------------	

	// Method to check if id exists or not
	public boolean idExists(int id,HashMap<Integer,Employee> hm)
	{
		for(Map.Entry<Integer,Employee>h:hm.entrySet())
		{
			if(h.getValue().ID==id)
			{
				System.out.println("ID: "+id+" Exists");
				return true;
			}
		}
		System.out.println("ID: "+id+" NOT FOUND");
		return false;
	}
//---------------------------------------------------------------------------------------------------------------------------------

	// Method to Calculate total number of Employees
	public void totalEmployees(HashMap<Integer,Employee> hm)
	{
		int count=0;
		for(Map.Entry<Integer,Employee>h:hm.entrySet())
		{
			count++;
		}
		System.out.println("Total Number of Employees: "+count);
	}
	
}

//---------------------------------------------------------------------------------------------------------------------------------

package employeeRecord;
import java.util.*;

public class MainEmployee
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		
		// Creating HashMap
		LogicEmployee le = new LogicEmployee();
		HashMap<Integer,Employee> hm = le.createMap();
		
		// Finding total Employees
		le.totalEmployees(hm);
		
		// Display
		Employee.line();
		le.displayDetails(hm);
		
		// View by ID
		Employee.line();
		System.out.println("Enter the Id to Search: ");
		int id = s.nextInt();
		
		if(le.idExists(id, hm))
		{
			le.searchByID(id, hm);
		}
		
		// Update by Id
		Employee.line();
		System.out.println("Enter the Id to Update: ");
		id = s.nextInt();
		
		if(le.idExists(id, hm))
		{
			le.updateSalary(id, hm);
		}
		
		le.displayDetails(hm);
		
		// Delete by id
		Employee.line();
		System.out.println("Enter the Id to Delete: ");
		id = s.nextInt();
		
		if(le.idExists(id, hm))
		{
			le.deleteEmployee(id, hm);
		}
		le.displayDetails(hm);
		
		
	}
}

package employeeLeaveManagement;

public class Employee
{
	int ID;
	String name;
	int leave;
	
	public Employee(int ID, String name, int leave)
	{
		this.ID = ID;
		this.name = name;
		this.leave = leave;
	}
	
//------------------------------------------------------------------------------------------------------------------------------------------------
	
	public static void line()
	{
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
	}

//------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void displayDetails()
	{
		System.out.println("===============================================EMPLOYEE DETAILS==========================================================");
		System.out.println("Employee ID     : "+ID);
		System.out.println("Employee ID     : "+name);
		System.out.println("Available Leave : "+leave);
		line();		
	}
	
	public void applyLeave(int days) throws InsufficientLeaveException
	{
		System.out.println("==========================================Processing Leaves======================================");
		
		if(days<0)
		{
			throw new InsufficientLeaveException("The Requested leave days cant be Negitive...");
		}
		else if(days>leave)
		{
			throw new InsufficientLeaveException("Not Enough Leaves, Leaves Left: "+leave);
		}
		else
		{
			leave=leave-days;
			System.out.println("Leaves of "+days+" Proceeded Successfully, Remaining Leaves: "+leave);
			line();
		}
		
	}
}

//------------------------------------------------------------------------------------------------------------------------------------------------

//Develop a Java application to manage employee leave requests.
//•	Create a class Employee with employee ID, employee name, and available leave days.
//•	Create a custom exception class named   .
//•	Implement a method applyLeave(int days) to process an employee's leave request.
//•	Throw the custom exception if the requested leave days exceed the available leave balance or if the requested number of days is not positive.
//•	Handle the exception and display an appropriate message.
//•	Update the available leave balance only when the request is valid.

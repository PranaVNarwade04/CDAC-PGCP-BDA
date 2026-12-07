package salaryabstraction;

public abstract class Employee
{
	int employeeId;
	String employeeName;
	int basicSalary;
	
	
	
	public Employee(int employeeId, String employeeName, int basicSalary) 
	{
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.basicSalary = basicSalary;
	}

	// atleast one abstract method
	public abstract void calculateSalary();
	
	public static void line()
	{
		System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
	// concrete method
	public void displayDetails()
	{
		line();
		System.out.println("Employee ID           : "+employeeId);
		System.out.println("Employee Name         : "+employeeId);
		System.out.println("Basic Salary          : "+basicSalary);
		line();
	}
	

	
	
}

//Problem 1: Employee Salary Calculation
//Create an abstract class Employee with instance variables employeeId, employeeName, and basicSalary. Declare an abstract method calculateSalary() and a concrete method displayDetails().
//Create two subclasses, PermanentEmployee and ContractEmployee.
//•	PermanentEmployee: Calculate salary by adding HRA (20% of basic salary) and DA (10% of basic salary).
//•	ContractEmployee: Calculate salary by adding a fixed allowance of ₹3,000 to the basic salary.
//Create objects of both subclasses and display employee details and the calculated salary.

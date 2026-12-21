package employeeRecord;

public class Employee
{
	int ID;
	String name;
	String department;
	int salary ;
	
	public Employee(int ID, String name, String department, int salary)
	{
		this.ID = ID;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}
	
	public static void line()
	{
		System.out.println("------------------------------------------------------------------------------------------------------------------");
	}
	
	public void displayDetials()
	{
		line();
		System.out.println("Employee ID         : "+ID);
		System.out.println("Employee Name       : "+name);
		System.out.println("Employee department : "+department);
		System.out.println("Employee Salary     : "+salary);
		line();
	}
	
	
}

package salaryabstraction;

public class ContractEmployee extends Employee
{

	public ContractEmployee(int employeeId, String employeeName, int basicSalary)
	{
		super(employeeId, employeeName, basicSalary);
	}
	
	@Override
	public void calculateSalary()
	{
		float totalSalary = basicSalary + 3000;
		System.out.println("Basic Salary: "+basicSalary);
		System.out.println("-----------------------------------------");
		System.out.println("Permanent Employee Total Salary: "+totalSalary);
		Employee.line();
	}
}

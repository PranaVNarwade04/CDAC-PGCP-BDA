package salaryabstraction;

public class PermanentEmployee extends Employee
{
	public PermanentEmployee(int employeeId, String employeeName, int basicSalary)
	{
		super(employeeId, employeeName, basicSalary);
	}

	@Override
	public void calculateSalary()
	{

		float HRA = basicSalary*0.2f;
		float DA= basicSalary*0.10f;
		float totalSalary = basicSalary + HRA + DA ;
		System.out.println("Basic Salary: "+basicSalary);
		System.out.println("HRA: "+HRA);
		System.out.println("DA: "+DA);
		System.out.println("-----------------------------------------");
		System.out.println("Permanent Employee Total Salary: "+totalSalary);
		Employee.line();
	}
}

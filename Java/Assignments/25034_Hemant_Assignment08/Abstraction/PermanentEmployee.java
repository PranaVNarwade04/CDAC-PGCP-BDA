package Abstraction;

public class PermanentEmployee extends Employee {
	double hra=0.20;
	double da=0.10;
	
	PermanentEmployee(int employeeId, String employeeName, double basicSalary)
	{super(employeeId, employeeName, basicSalary);
	

	}
	@Override
	double calculateSalary() {
		return basicSalary + (basicSalary * hra) + (basicSalary * da);
	}
}

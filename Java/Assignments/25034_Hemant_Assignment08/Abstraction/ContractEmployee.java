package Abstraction;

public class ContractEmployee extends Employee {
	double allowance=3000;
	
	public ContractEmployee(int employeeId, String employeeName, double basicSalary) {
	super(employeeId, employeeName, basicSalary);
	}
	
	@Override
	double calculateSalary() {
		// TODO Auto-generated method stub
		return basicSalary + allowance;
	}
}

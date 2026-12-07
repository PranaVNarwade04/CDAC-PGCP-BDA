package Abstraction;

public abstract class Employee {
	int employeeId;
	String employeeName;
	double basicSalary;
	public Employee(int employeeId, String employeeName, double basicSalary) {
//		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.basicSalary = basicSalary;
	}
	
	abstract double calculateSalary();
	
	void displaydetails() {
		System.out.println("Employee ID : " +employeeId);
		System.out.println("Employee Name : " +employeeName);
		System.out.println("Basic Salary : " +basicSalary);
	}
	

}


package salaryabstraction;

import java.util.Scanner;

public class MainEmployee
{ 
	public static void main(String[] args) {	

	Scanner s =  new Scanner(System.in);
	
	System.out.println("Enter the Employee ID: ");
	int employeeId= s.nextInt();
	
	System.out.println("Enter the Employee Name: ");
	String employeename= s.next();
	
	System.out.println("Enter the Employee's Basic Salary: ");
	int basicSalary= s.nextInt();
	Employee.line();
	
	PermanentEmployee p = new PermanentEmployee(employeeId,employeename,basicSalary);
	p.calculateSalary();
	
	ContractEmployee c = new ContractEmployee(employeeId,employeename,basicSalary);
	c.calculateSalary();
	
	
	s.close();
	}
}

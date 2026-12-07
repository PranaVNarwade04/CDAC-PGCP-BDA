package Abstraction;

public class EmployeeMain {
	public static void main(String[] args) {
		
		Employee e1 = new PermanentEmployee(101,"Rahul",25647);
		Employee e2 = new ContractEmployee(102, "Amit", 15000);
		
		System.out.println("Permnent Employee Details : ");
		e1.displaydetails();
//		e1.calculateSalary();
		System.out.println("Permanent Employee Salary: " + e1.calculateSalary());
		
		System.out.println("Contract Employee Details : ");
		e2.displaydetails();
		System.out.println("Contract Employee Salary: " + e2.calculateSalary());
		
	}

}

package Assignment_7;

public class EmployeeMain {
	public static void main(String[] args) {
		
		Employee e;
		PermanentEmployee p = new PermanentEmployee(101,"Rahul" ,30000 );
		ContractEmployee c = new ContractEmployee(102,"Amit", 25000,5200);
		 System.out.println("--- Permanent Employee ---");
	        e = p;
	        e.displayDetails();
	        System.out.println("Calculated Salary: " + e.calculateSalary());

	        System.out.println("\n--- Contract Employee ---");
	        e = c;
	        e.displayDetails();
	        System.out.println("Calculated Salary: " + e.calculateSalary());
	    }
	}



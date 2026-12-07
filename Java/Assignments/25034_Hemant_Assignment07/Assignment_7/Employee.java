package Assignment_7;

public class Employee {
	int eID;
	String eName;
	double bsal;
	
	public Employee(int eID, String eName, double bsal) {
//		super();
		this.eID = eID;
		this.eName = eName;
		this.bsal = bsal;
	}
	
	double calculateSalary(){
		
		return bsal;
	}
	void displayDetails() {
	System.out.println("Employee ID : "+eID);
	System.out.println("Employee Name : "+eName);
	System.out.println("Basic Salary : "+bsal);
	}
}

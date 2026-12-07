package Assignment_7;

public class PermanentEmployee extends Employee{
	public PermanentEmployee(int eID, String eName, double bsal) {
		super(eID,eName,bsal);
	}
	
	@Override
	double calculateSalary() {
		double hra = bsal * 0.20;
		double da = bsal * 0.10;
		
		return bsal+hra+da;
	}
	

}

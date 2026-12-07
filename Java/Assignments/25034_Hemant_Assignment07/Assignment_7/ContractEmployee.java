package Assignment_7;

public class ContractEmployee extends Employee {
	
	double allowance;
	
	public ContractEmployee(int eID, String eName, double bsal,double allowance) {
		super(eID,eName,bsal);
		this.allowance = allowance;
		
	}
	@Override
	double calculateSalary() {
		return bsal + allowance;
	}
	
	

}

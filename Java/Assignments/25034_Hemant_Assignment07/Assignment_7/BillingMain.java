package Assignment_7;

public class BillingMain {
	
	public static void main(String[] args) {
		Billing b = new Billing();
		
		b.calculateBill(1000);
		b.calculateBill(1000,3);
		b.calculateBill(1000,3,15);
		
		
	}
}

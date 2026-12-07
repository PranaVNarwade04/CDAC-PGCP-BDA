package Assignment_7;

public class Payment {
	int paymentID;
	double paymentAmount;
	public Payment(int paymentID, double paymentAmount) {
//		super();
		this.paymentID = paymentID;
		this.paymentAmount = paymentAmount;
	}
	
	void processPayment() {
		
		System.out.println("Payment ID : "+paymentID);
		System.out.println("Payment Amount : "+paymentAmount);
	}
	
	

}

package Assignment_7;

public class CreditCardPayment extends Payment {
	
	String cardTransactionReference;

	public CreditCardPayment(int paymentID, double paymentAmount,String cardTransactionReference) {
		super(paymentID,paymentAmount);
		
		this.cardTransactionReference = cardTransactionReference;
	}
	
	@Override
	void processPayment() {
		double fee = paymentAmount * 0.02;
		 System.out.println("Payment ID: " + paymentID);
	        System.out.println("Payment Amount: " + paymentAmount);
	        System.out.println("Card Transaction Reference: " + cardTransactionReference);
	        System.out.println("Processing Fee: " + fee);
	        System.out.println("Total Amount: " + (paymentAmount + fee));
	    }

}

package paymentProcessing;

public class UPIPayment implements Payment
{
	String mobileNumber;
	String upiId;
	
	public UPIPayment(String mobileNumber, String upiId)
	{
		super();
		this.mobileNumber = mobileNumber;
		this.upiId = upiId;
	}



	@Override
	public void makePayment(double amount)
	{
		System.out.println("Payment with Amount: "+amount+" Processed Succesfully by UPI");
		
	}

}

//Problem 1: Payment Processing System
//Create an interface Payment with an abstract method makePayment(double amount).
//Implement the interface in two classes, CreditCardPayment and UPIPayment.
//•	CreditCardPayment: Include instance variables cardHolderName, cardNumber, and bankName. Implement makePayment() to display the cardholder details and payment amount.
//•	UPIPayment: Include instance variables upiId and mobileNumber. Implement makePayment() to display the UPI details and payment amount.

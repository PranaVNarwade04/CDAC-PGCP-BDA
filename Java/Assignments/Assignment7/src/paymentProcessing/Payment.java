package paymentProcessing;

public interface Payment
{
	// we can skip abstract keyword if we want
	public abstract void makePayment(double amount);

}


//Problem 1: Payment Processing System
//Create an interface Payment with an abstract method makePayment(double amount).
//Implement the interface in two classes, CreditCardPayment and UPIPayment.
//•	CreditCardPayment: Include instance variables cardHolderName, cardNumber, and bankName. Implement makePayment() to display the cardholder details and payment amount.
//•	UPIPayment: Include instance variables upiId and mobileNumber. Implement makePayment() to display the UPI details and payment amount.
//Create objects of both classes and demonstrate payment processing using interface references.

package paymentProcessing;

public class CreditCardPayment implements Payment
{
	String cardHolderName;
	int cardNumber;
	String bankName;
	
	public CreditCardPayment(String cardHolderName, int cardNumber, String bankName)
	{
		super();
		this.cardHolderName = cardHolderName;
		this.cardNumber = cardNumber;
		this.bankName = bankName;
	}

	@Override
	public void makePayment(double amount)
	{
		System.out.println("Payment with Amount: "+amount+" Processed Succesfully by Card");
	}
	
}

package paymentProcessing;
import java.util.Scanner;

public class PaymentMain
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the Amount to Transfer : ");
		int amount = s.nextInt();
		
		System.out.println("Choice of Payment: ");
		System.out.println("1.CARD");
		System.out.println("2.UPI");
		
		System.out.println("Enter Your Choice: ");
		int choice = s.nextInt();
				
		switch(choice)
		{
		
			case 1:
			{
				System.out.println("-------------------------------------ENTER CARD DETAILS------------------------------------------------");
				System.out.println("Card Holder Name ");
				String cardHolderName = s.next();
				
				System.out.println("Card Number: ");
				int cardNumber = s.nextInt();
				
				System.out.println("Bank Number: ");
				String bankName = s.next();
				
				CreditCardPayment c = new CreditCardPayment(cardHolderName,cardNumber,bankName);
				c.makePayment(amount);
				System.out.println("------------------------------------------------------------------------------------------------------------");
				break;
			}
			
			case 2:
			{
				System.out.println("-------------------------------------ENTER UPI DETAILS------------------------------------------------");
				System.out.println("Enter the UPI ID: ");
				String upiId= s.next();
				
				System.out.println("Enter Phone No: ");
				String mobileNumber= s.next();
				
				UPIPayment u = new UPIPayment(mobileNumber,upiId);
				u.makePayment(amount);
				System.out.println("------------------------------------------------------------------------------------------------------------");
				s.close();
				break;
			}
			
			default:
			{
				System.out.println("WRONG INPUT Enter 1 or 2 Only---");
				System.out.println("------------------------------------------------------------------------------------------------------------");
		
			}	
		}
		
	}
		
}

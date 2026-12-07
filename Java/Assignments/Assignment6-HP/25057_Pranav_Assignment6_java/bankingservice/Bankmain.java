package bankingservice;
import java.util.Scanner;
public class Bankmain 
{
   public static void main(String[] args) 
   {
	Scanner s = new Scanner(System.in);
	 BankAccount.line();
	System.out.println("Enter Your Account Number: ");
	int num=s.nextInt();
	
	System.out.println("Enter your Account Holder's Name: ");
	String name = s.next();
	
	System.out.println("Enter your current balance: ");
	int balance = s.nextInt();
	
	System.out.println("intrest rate is: ");
	float rate = s.nextFloat();
	
	System.out.println("Time period: ");
	float year = s.nextFloat();
	
	System.out.println("overdraft limit: ");
	float limit = s.nextFloat();
	
	System.out.println("requested amount: ");
	int requestamount = s.nextInt();
	
	 BankAccount.line();
	 
	 SavingsAccount as = new SavingsAccount(num,name,balance,rate,year);
	 as.simpleIntreset();
	 as.DisplayDetails();
	 
	 CurrentAccount ca = new CurrentAccount(num,name,balance,limit);
	 
	 ca.DisplayDetails(requestamount);
	 ca.withdrawal(requestamount);
	 
	 ca.DisplayDetails(requestamount);
	 s.close();
	 
	 
	 
	}

   
   
  
   

}

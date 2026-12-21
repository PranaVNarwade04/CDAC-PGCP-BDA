package bankingService;

import java.util.Scanner;

public class MainBank
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		
		BankAccount.line();
		System.out.println("Enter the Account Number: ");
		int number=s.nextInt();
		
		System.out.println("Enter the Name of Account Holder: ");
		String name=s.next();
		
		System.out.println("Enter the Current Account Balance: ");
		int balance=s.nextInt();
		
		System.out.println("Enter the Rate of Intrest: ");
		float rate=s.nextFloat();
		
		System.out.println("Enter the Time of Intrest in Years: ");
		float years=s.nextFloat();
		
		System.out.println("Enter the Overdraft Limit: ");
		int limit=s.nextInt();
		
		System.out.println("Enter the Requested Withdrawl: ");
		int reqWithdraw=s.nextInt();
		
		SavingsAccount sa = new SavingsAccount(number,name,balance,rate,years);
		sa.displayDetails();
		
		CurrentAccount ca = new CurrentAccount(number,name,balance,limit,reqWithdraw);
		System.out.println("Displaying Details Before Withdraw");
		
		ca.displayDetails();
		
		ca.checkBalance();
		
		System.out.println("Displaying Details After Withdraw");
		ca.displayDetails();
		
		s.close();
	}
}

package bankingservice;

public class BankAccount
{  
	int num ;
	String name;
	int balance;
	
	public BankAccount(int num, String name, int balance) 
	{
		this.num = num;
		this.name = name;
		this.balance = balance;
	}
	 
	public void DisplayDetails()
	{
		System.out.println("-----------------------------------------------------BANK ACCOUNT-----------------------------------------------------------------");
		System.out.println("Account ID: "+ num);
		System.out.println("Account Holder Name: "+ name);
		System.out.println("Account Current Balance "+ balance);
	}
	
	public static void line()
	{
		System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
}



//Type: Hierarchical Inheritance
//Develop a Java application for a bank that offers different types of accounts to its customers.
//Create a base class BankAccount with account number, account holder name, and account balance. Include methods to display account details and the current balance.
//Create two derived classes:
//•	SavingsAccount: Add the annual interest rate and calculate the interest for a specified number of years using simple interest.
//•	CurrentAccount: Add the overdraft limit and determine whether a requested withdrawal can be permitted based on the available balance and overdraft limit.
//Requirements:
//1.	Initialize account details and account-specific information using constructors.
//2.	In SavingsAccount, calculate and display the interest and balance after adding the interest.
//3.	In CurrentAccount, validate a withdrawal request and update the balance if the withdrawal is permitted.
//4.	Display the account details and the updated balance for each account type.
//5.	Demonstrate hierarchical 

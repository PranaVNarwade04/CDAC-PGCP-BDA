package hashMapBank;

public class BankAccount
{
	int accountNo;
	String accountHolderName;
	double balance;
	
	public BankAccount(int accountNo, String accountHolderName, double balance)
	{
		this.accountNo = accountNo;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}
	
	public static void line()
	{
		System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
	public void displayDetails()
	{
		System.out.println("=================================================================Bank Account Details============================================================================================");
		System.out.println("Account Number          :"+accountNo);
		System.out.println("Account Holder's Name   :"+accountHolderName);
		System.out.println("Account Balance         :"+balance);
		BankAccount.line();
	}
	
}

//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

/*
Problem: Bank Account Management System
Type: Menu-Driven HashMap with Objects
Time Limit: 1 Hour

Scenario:
Develop a Java application using a HashMap to manage bank accounts. The account number (an integer) will serve as the unique Key, and the BankAccount object will be the Value.

1. Create the Model Class: BankAccount

Attributes: accountNo (int), accountHolderName (String), balance (double).

Requirements:

Create a parameterized constructor to initialize all variables.

Create a displayAccount() method that prints the Account Number, Name, and current Balance.

2. Create the Main Execution Class: BankMain

Initialize a Scanner and a HashMap<Integer, BankAccount>.

Create an infinite while loop displaying the following menu:

Open New Account (CREATE): Prompt the user for an account number, name, and initial balance. Create the BankAccount object and put it into the HashMap.

View Account by Number (READ): Prompt for an account number. Check if it exists. If yes, display its details. If no, print "Account Not Found".

Deposit Money (UPDATE): Prompt for an account number. If it exists, ask for an amount to deposit. Add that amount to the account's balance and display the updated details.

Close Account (DELETE): Prompt for an account number. If it exists, remove it from the HashMap and print a success message.

Display All Accounts: Iterate through the HashMap and call the displayAccount() method for every stored object.

Exit: Break the loop and close the scanner. */
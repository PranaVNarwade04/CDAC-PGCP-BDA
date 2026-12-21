package bankingTransaction;

public class BankAccount
{
	int number;
	String name;
	double balance;
	
	BankAccount(int number,String name,double balance)
	{
		this.number=number;
		this.name=name;
		this.balance=balance;
	}
	
	public static void line()
	{
		System.out.println("---------------------------------------------------------------------------------------------------------------");
	}
	
	public void deposit(double amount)
	{
		balance = balance+amount;
		System.out.println("Amount Transfered: "+amount);
		System.out.println("New Balance      : "+balance);
		line();
	}
	
	public void deposit(double amount, String transactionReference) 
	{
		balance = balance+amount;
		System.out.println("Transaction Reference: "+transactionReference);
		System.out.println("Amount Transfered    : "+amount);
		System.out.println("New Balance          : "+balance);
		line();
	}
	
	public void deposit(double amount, String transactionReference, String depositMode) 
	{
		balance = balance+amount;
		System.out.println("Deposit Mode         :"+depositMode);
		System.out.println("Transaction Reference: "+transactionReference);
		System.out.println("Amount Transfered    : "+amount);
		System.out.println("New Balance          : "+balance);
		line();
	}
	
	public void displayDetails()
	{
		System.out.println("==========================Account Details==================================");
		System.out.println("Account Number            : "+number);
		System.out.println("Bank Account Holder's Name: "+name);
		System.out.println("Account Balance           : "+balance);
		line();
	}
}

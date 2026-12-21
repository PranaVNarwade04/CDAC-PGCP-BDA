package bankingService;

public class BankAccount
{
	int number;
	String name;
	int balance;
	
	public BankAccount(int number,String name,int balance)
	{
		this.number=number;
		this.name=name;
		this.balance=balance;
	}

	public static void line()
	{
		System.out.println("-----------------------------------------------------------------------------------------------------------------------");
	}
	
	public void displayDetails()
	{
		System.out.println("=======================================Bank Account Details===================================");
		System.out.println("Account Number       : "+ number);
		System.out.println("Account Holder's Name: "+ name);
		System.out.println("Account Balance      : "+balance);
		line();
	}

}

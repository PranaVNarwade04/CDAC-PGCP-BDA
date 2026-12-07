package bankingservice;
public class CurrentAccount extends BankAccount
 {
	float limit;

	public CurrentAccount(int num, String name, int balance, float limit) 
	{
		super(num, name, balance);
		this.limit = limit;
	}
    
	public void withdrawal(int requestamount)
	{
		if (limit<requestamount) 
		{
			System.out.println("cant process limit is lower");	
		}
		else
		{
			balance=balance-requestamount;
			System.out.println("Withdrawal of: "+requestamount+" is successful amount left: "+balance);
		}
	}
		 public void DisplayDetails(int requestamount)
		{	
			super.DisplayDetails();
			System.out.println("-----------------------------------------------------CURRENT ACCOUNT-----------------------------------------------------------------");
			System.out.println("Overdraft Limit : "+ limit);
			System.out.println("requested amount : "+ requestamount);
			System.out.println("current balance"+ balance);
			BankAccount.line();
		}
}
	
	


//Create two derived classes:
//•	SavingsAccount: Add the annual interest rate and calculate the interest for a specified number of years using simple interest.
//•	CurrentAccount: Add the overdraft limit  and determine whether a requested withdrawal can be permitted based on the available balance and overdraft limit.
//Requirements:
//1.	Initialize account details and account-specific information using constructors.
//2.	In SavingsAccount, calculate and display the interest and balance after adding the interest.
//3.	In CurrentAccount, validate a withdrawal request and update the balance if the withdrawal is permitted.
//4.	Display the account details and the updated balance for each account type.
//5.	Demonstrate hierarchical 

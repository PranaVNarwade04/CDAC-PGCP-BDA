package bankingService;

public class CurrentAccount extends BankAccount
{
	int limit;
	int reqWithdraw;
	
	public CurrentAccount(int number,String name,int balance,int limit,int reqWithdraw)
	{
		super(number,name,balance);
		this.limit=limit;
		this.reqWithdraw=reqWithdraw;
	}
	
	public void checkBalance()
	{
		if(reqWithdraw>limit)
		{
			
			System.out.println("Requested Withdrawl Amount is Greater than Limit set: "+limit);
		}
		else
		{
			balance=balance-reqWithdraw;
			System.out.println("Amount: "+reqWithdraw+" withdrawn current balance: "+balance);
			super.line();
		}
	}
		
		public void displayDetails()
		{
			super.displayDetails();
			System.out.println("=========================Current Bank Account Details===================");
			System.out.println("Account overdraft limit: "+limit);
			System.out.println("Request Withdrawl      : "+reqWithdraw);
			super.line();
		}
}

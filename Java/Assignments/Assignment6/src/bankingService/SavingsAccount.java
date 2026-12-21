package bankingService;

public class SavingsAccount extends BankAccount
{
	float rate;
	float years;
	
	public SavingsAccount(int number,String name,int balance,float rate,float years)
	{
		super(number,name,balance);
		this.rate=rate;
		this.years=years;
	}
	
	public float SavingAccount()
	{

		float intrest=years*rate*balance;
		return intrest;
	}

	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("=======================Savings Account================================");
		System.out.println("Simple Intrest: "+SavingAccount());
		super.line();
	}
	
}

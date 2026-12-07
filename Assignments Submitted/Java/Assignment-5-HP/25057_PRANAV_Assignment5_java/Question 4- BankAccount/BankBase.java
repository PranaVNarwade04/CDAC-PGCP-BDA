package Bank;

public class BankBase
{
	int number;
	String name;
	int balance;
	
	static int accountCount=0 ;
	static String bankName=null;

//---------------------------------------------------------------------------------------------------------------------------------------------
	// Parameterized Constructor 
	public BankBase(int number,String name,int balance)
	{
		this.number = number ;
		this.name = name ;
		this.balance = balance;
		accountCount++;
	}
	
}

//---------------------------------------------------------------------------------------------------------------------------------------------
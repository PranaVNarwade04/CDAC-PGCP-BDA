package bankWithdrawal;

public class BankAccount
{
	int number ;
	double balance;
	
	public BankAccount(int number, double balance)
	{
		this.number = number;
		this.balance = balance;
	}
	
	public void withdraw(double amount)
	{
		try
		{
			if(amount<=0)
			{
				throw new IllegalArgumentException();
			}
			
			else if(amount>balance)
			{
				throw new ArithmeticException();
			}
			else
			{
				balance=balance-amount;
				System.out.println("Withdrawl of rs : "+amount+" Successfull, New Balance: "+balance);
			}
		}
		catch(IllegalArgumentException i)
		{
			System.out.println("Amount cant be 0 or Negitive");
		}
		catch(ArithmeticException a)
		{
			System.out.println("The Requested Withdrawl Amount should be Less or Equal to Balance Amount");
		}
	}
	
}



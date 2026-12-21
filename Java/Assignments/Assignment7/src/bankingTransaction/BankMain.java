package bankingTransaction;

public class BankMain
{
	public static void main(String[] args)
	{
		
	
	BankAccount acc1 = new BankAccount(101,"Pranav",10000);
	BankAccount acc2 = new BankAccount(102,"Rushi",20000);
	BankAccount acc3 = new BankAccount(103,"Rajesh",5000);

	acc1.displayDetails();
	acc1.deposit(1000);
	acc1.displayDetails();
	
	acc2.displayDetails();
	acc2.deposit(1000, "OK");
	acc2.displayDetails();
	
	acc3.displayDetails();
	acc3.deposit(1000,"Done","Online");
	acc3.displayDetails();
	}
}

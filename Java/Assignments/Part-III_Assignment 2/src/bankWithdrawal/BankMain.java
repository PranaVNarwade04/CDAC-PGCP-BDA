package bankWithdrawal;

public class BankMain
{
	public static void main(String[] args) {
		

	LogicBank lb = new LogicBank();
	BankAccount b1 = lb.addAccount();
	b1.withdraw(2000);
	LogicBank.line();
	
	BankAccount b2=lb.addAccount();
	b2.withdraw(1500);
	LogicBank.line();
	
	}
}

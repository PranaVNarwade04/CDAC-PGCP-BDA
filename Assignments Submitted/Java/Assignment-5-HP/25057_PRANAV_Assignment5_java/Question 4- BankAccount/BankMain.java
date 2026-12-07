package Bank;

public class BankMain

{
	public static void main(String[] args) 
	{
	BankLogic bl = new BankLogic();
	BankBase [] AccArr= bl.CreateCustomerArray();
	BankLogic.displayAcc(AccArr);
	}
}
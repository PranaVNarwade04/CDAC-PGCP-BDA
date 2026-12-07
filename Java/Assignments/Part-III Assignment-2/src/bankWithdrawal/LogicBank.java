package bankWithdrawal;
import java.util.Scanner;

public class LogicBank
{
	Scanner s = new Scanner(System.in);
	
	public BankAccount addAccount()
	{
		System.out.println("Enter Bank Account Number: ");
		int aNo=s.nextInt();
		
		System.out.println("Enter Bank Account Balance: ");
		double aBal=s.nextDouble();
		
		BankAccount b= new BankAccount(aNo,aBal);
		return b;
		
	}
	
	public static void line()
	{
		System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
}

//----------------------------------------------------------------------------------------------------------------------------------
package Bank;

import java.util.Scanner;

public class BankLogic
{
	
	public static void line()
	{
		System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
//---------------------------------------------------------------------------------------------------------------------------------------------
	
	
	public BankBase[] CreateCustomerArray()
	{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the Name of Bank: ");
		BankBase.bankName=s.next();
		
		// Creating Array with Size 5
		BankBase [] AccArr = new BankBase[5];
		
		for(int i=0;i<5;i++)
		{
			System.out.println("-----------------------------------Details of "+(i+1)+"th Account-----------------------------------");
		    s.nextLine();
			
		    System.out.println("Enter the Bank Account Number: ");
			int number =  s.nextInt();
			
		    System.out.println("Enter the Account Holder's Name: ");
			String name =  s.next();
			
		    System.out.println("Enter the Bank Account Balance: ");
			int balance =  s.nextInt();
			
			AccArr[i] = new BankBase(number,name,balance);
		}
		
		s.close();
		return AccArr;
	}
	
//---------------------------------------------------------------------------------------------------------------------------------------------

	public static void displayAcc(BankBase [] AccArr)
	{
		line();
		System.out.println("Bank Name"+BankBase.bankName);
		System.out.println("No of Accounts in Bank: "+BankBase.accountCount);
		line();
		for (int i=0;i<5;i++)
		{
			System.out.println("Bank Account Number: "+ AccArr[i].number);
			System.out.println("Bank Account Name: "+ AccArr[i].name);
			System.out.println("Bank Account Balance: "+ AccArr[i].balance);
			line();
		}
		
		
		MaxBalance(AccArr);
		combinedBal(AccArr);
		
	}

//---------------------------------------------------------------------------------------------------------------------------------------------

	public static void combinedBal(BankBase [] AccArr)
	{
		int combined=0;
		for (int i=0;i<5;i++)
		{
			combined = combined + AccArr[i].balance;
		}
		System.out.println("Total combined Balance of Accounts is: "+combined);
	}

//---------------------------------------------------------------------------------------------------------------------------------------------
	
	public static void MaxBalance(BankBase [] AccArr)
	{
		int maxBal=0;
		for (int i=0;i<5;i++)
		{
			if(maxBal<AccArr[i].balance);
			{
				maxBal = AccArr[i].balance;
			}
		}
		System.out.println("Max Balance of Accounts is: "+maxBal);
	}
	
}
	
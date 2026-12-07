package hashMapBank;
import java.util.*;

public class BankLogic
{
	Scanner s = new Scanner(System.in);
	
	public void CREATE(HashMap<Integer,BankAccount> hm)
	{
		System.out.println("----------------------------------------------------------------------Creating Account----------------------------------------------------------------------------------------");
		System.out.println("Enter Account Number         :       ");
		int no=s.nextInt();
		
		System.out.println("Enter Account Holder's Name  :       ");
		String name=s.next();
		
		System.out.println("Enter Account Balance        :       ");
		double bal=s.nextDouble();
		
		BankAccount ba = new BankAccount(no,name,bal);
		hm.put(no,ba);

		System.out.println("Account with Account Number: "+no+" Created SUCCESSFULLY ! ");
		BankAccount.line();
	}
	
//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void READ(HashMap<Integer,BankAccount> hm)
	{
		System.out.println("-----------------------------------------------------------------------------------Reading Account using NO------------------------------------------------------------------------------");
		System.out.println("Enter Account Number of Account to View: ");
		int no=s.nextInt();
		
		if(hm.containsKey(no))
		{
			BankAccount obj=hm.get(no);
			obj.displayDetails();
		}
		else
		{
			System.out.println("Account with Account Number: "+no+" NOT FOUND! ");
		}
		BankAccount.line();
	}

//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void UPDATE(HashMap<Integer,BankAccount> hm)
	{
		System.out.println("-----------------------------------------------------------------------------------Reading Account using NO------------------------------------------------------------------------------");
		System.out.println("Enter Account Number of Account to UPDATE : ");
		int no=s.nextInt();
		
		if(hm.containsKey(no))
		{
			System.out.println("Enter new Price to UPDATE the Account :");
			double bal =s.nextDouble();
			
			BankAccount acc=hm.get(no);
			acc.balance=bal+acc.balance;
			System.out.println("Account with Account Number: "+no+" Balance Updated to: "+bal);
			
		}
		else
		{
			System.out.println("Account with Account Number: "+no+" NOT FOUND! ");
		}
		BankAccount.line();
	}

//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	

	public void DELETE(HashMap<Integer,BankAccount> hm)
	{
		System.out.println("-----------------------------------------------------------------------------------Reading Account using NO------------------------------------------------------------------------------");
		System.out.println("Enter Account Number of Account to DELETE : ");
		int no=s.nextInt();
		
		if(hm.containsKey(no))
		{
			BankAccount acc=hm.get(no);
			hm.remove(no);
			System.out.println("Account with Account Number: "+no+" DELETED SUCCESSFULLY!");
		}
		else
		{
			System.out.println("Account with Account Number: "+no+" NOT FOUND! ");
		}
		BankAccount.line();
	}
//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

	public void VIEW(HashMap<Integer,BankAccount> hm)
	{
		for(Map.Entry<Integer, BankAccount> entry:hm.entrySet())
		{
			BankAccount acc= entry.getValue();
			acc.displayDetails();
		}
	}

}

//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

/*
2. Create the Main Execution Class: BankMain

Initialize a Scanner and a HashMap<Integer, BankAccount>.

Create an infinite while loop displaying the following menu:

Open New Account (CREATE): Prompt the user for an account number, name, and initial balance. Create the BankAccount object and put it into the HashMap.

View Account by Number (READ): Prompt for an account number. Check if it exists. If yes, display its details. If no, print "Account Not Found".

Deposit Money (UPDATE): Prompt for an account number. If it exists, ask for an amount to deposit. Add that amount to the account's balance and display the updated details.

Close Account (DELETE): Prompt for an account number. If it exists, remove it from the HashMap and print a success message.

Display All Accounts: Iterate through the HashMap and call the displayAccount() method for every stored object.

Exit: Break the loop and close the scanner. */
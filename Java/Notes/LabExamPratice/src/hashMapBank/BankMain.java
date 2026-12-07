package hashMapBank;
import java.util.*;

public class BankMain
{
public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);
	HashMap<Integer,BankAccount> hm = new HashMap<Integer,BankAccount>();
	BankLogic bl = new BankLogic();
	boolean run=true;

	
	while(run)
	{
		
		System.out.println("------------------------------------------------------------------------------------------MENU------------------------------------------------------------------------------------------");
		System.out.println("1. CREATE    ");
		System.out.println("2. READ    ");
		System.out.println("3. UPDATE    ");
		System.out.println("4. DELETE    ");
		System.out.println("5. VIEW    ");
		System.out.println("6. EXIT    ");
		BankAccount.line();
		
		System.out.println("Enter Your Choice: ");
		int choice=sc.nextInt();
		
		switch(choice)
		{
			case 1:
			{
				bl.CREATE(hm);
				break;
			}
			case 2:
			{
				bl.READ(hm);
				break;
			}
			case 3:
			{
				bl.UPDATE(hm);
				break;
			}
			case 4:
			{
				bl.DELETE(hm);
				break;
			}
			case 5:
			{
				bl.VIEW(hm);
				break;
			}
			case 6:
			{
				System.out.println("-------------------------------------------------------------------------------------------EXITING--------------------------------------------------------------------------------");
				run=false;
				sc.close();
				break;
			}
			default:
			{
				System.out.println("Wrong Input Please Try Again with choices:1-6 ONLY: ");
				BankAccount.line();
				break;
			}
		}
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

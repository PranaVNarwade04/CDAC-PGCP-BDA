package bankingservice;
public class SavingsAccount extends BankAccount 
{   
	float rate;	
	float year;
	
	
  public SavingsAccount(int num, String name, int balance, float rate, float year) {
		super(num, name, balance);
		this.rate = rate;
		this.year = year;
	}


  public float simpleIntreset()
  { 
	  float Si = ((balance * rate*year)/100);
	  return Si;
	  
  }
  
	public void DisplayDetails()
	{
		super.DisplayDetails();
		System.out.println("-----------------------------------------------------SAVING ACCOUNT-----------------------------------------------------------------");
		System.out.println("intreset rate: "+ rate);
		System.out.println("time of intreset : "+ year);
		System.out.println("Simple intreset is"+ simpleIntreset());
		BankAccount.line();
	}
}


//Create two derived classes:
//•	SavingsAccount: Add the annual interest rate and calculate the interest for a specified number of years using simple interest.
//•	CurrentAccount: Add the overdraft limit and determine whether a requested withdrawal can be permitted based on the available balance and overdraft limit.
//Requirements:
//1.	Initialize account details and account-specific information using constructors.
//2.	In SavingsAccount, calculate and display the interest and balance after adding the interest.
//3.	In CurrentAccount, validate a withdrawal request and update the balance if the withdrawal is permitted.
//4.	Display the account details and the updated balance for each account type.
//5.	Demonstrate hierarchical 

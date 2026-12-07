package cdac;

import java.util.*;

public class BankAccount
{
	int ac_no;
	String ac_name;
	double ac_bal;
	
	public static void line()
	{
		System.out.println("---------------------------------------------------------------------------------------");
	}
	
	void read()
	{
		Scanner sc = new Scanner(System.in);
		
		line();
		System.out.println("Enter Account No: ");
		ac_no=sc.nextInt();
		
		System.out.println("Enter Name of Account: ");
		ac_name=sc.next();
		
		System.out.println("Enter Balance: ");
		ac_bal= sc.nextDouble();
		
	}
	
	void display()
	{
		System.out.println("Account Number: "+ac_no);
		System.out.println("Name: "+ac_name);
		System.out.println("Balance: "+ac_bal);
		System.out.println("Category: "+checkCategory());
		line();
	}
	
	String checkCategory()
	{
		String category;
		if(ac_bal<0)
		{
			System.out.println("Invalid Balance Input");
			category="-1";
		}
		else if(ac_bal<=25000)
		{
			category="Basic" ;
		}
		else if(ac_bal<=100000)
		{
			category="Standard";
		}
		else
		{
			category="Premium";
		}
		
		return category;
	}
	
	public static void main(String[] args)
	{
		System.out.println("-----Account 1 Details-----");
		BankAccount acc1 = new BankAccount();
		acc1.read();
		acc1.display();
		
		System.out.println("-----Account 2 Details-----");
		BankAccount acc2 = new BankAccount();
		acc2.read();
		acc2.display();
		
		System.out.println("-----Account 3 Details-----");
		BankAccount acc3 = new BankAccount();
		acc3.read();
		acc3.display();
	}
	
	
}


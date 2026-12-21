package cdac;

import java.util.Scanner;

public class ShoppingBill
{
	int ID;
	String name;
	int purchase_amount;
	
	public static void line()
	{
		System.out.println("---------------------------------------------------------------------------------------");
	}
	
	void read()
	{
		Scanner sc = new Scanner(System.in);
		
		line();
		System.out.println("Enter Order ID: ");
		ID=sc.nextInt();
		
		System.out.println("Enter Customer : ");
		name=sc.next();
		
		System.out.println("Enter Purchase Amount: ");
		purchase_amount= sc.nextInt();
		
	}
	
	void display()
	{
		System.out.println("Order ID: "+ID);
		System.out.println("Customer Name: "+name);
		System.out.println("Purchase Amount: "+purchase_amount);
		double discount=calculateDiscount();
		System.out.println("Discount: "+discount);
		System.out.println("Final Amount: "+(purchase_amount-discount));
		line();
	}
	
	double calculateDiscount()
	{
		double discount;
		
		if(purchase_amount>10000)
		{
			discount= purchase_amount*0.15;
		}
		else if(purchase_amount>5000)
		{
			discount=purchase_amount*0.10;
		}
		else if(purchase_amount<0)
		{
			System.out.println("INVALID INPUT, Purchase Amount cant be Negitive");
			purchase_amount=0;
			return 0;
		}
		else if(purchase_amount>1000)
		{
			discount=purchase_amount*0.05;
		}
		else
		{
			discount=0;
		}
		return discount;
	}
	
	public static void main(String[] args)
	{
		System.out.println("---Order 1 Details---");
		ShoppingBill order1 = new ShoppingBill();
		order1.read();
		order1.display();
		
		System.out.println("---Order 2 Details---");
		ShoppingBill order2 = new ShoppingBill();
		order2.read();
		order2.display();
		
		System.out.println("---Order 3 Details---");
		ShoppingBill order3 = new ShoppingBill();
		order3.read();
		order3.display();
		
	}
	
}

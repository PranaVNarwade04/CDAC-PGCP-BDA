package cdac;

import java.util.Scanner;

public class ElectricityBill
{
	String name;
	int houseNo;
	int unit;
	
	public static void line()
	{
		System.out.println("---------------------------------------------------------------------------------------");
	}
	
	
	void read()
	{
		Scanner sc = new Scanner(System.in);
		
		line();
		System.out.println("Enter customer name: ");
		name=sc.next();
		
		System.out.println("Enter House no: ");
		houseNo=sc.nextInt();
		
		System.out.println("Enter Unit: ");
		unit= sc.nextInt();
		
	}
	
	void display()
	{
		System.out.println("Name: "+name);
		System.out.println("Name: "+houseNo);
		System.out.println("Name: "+unit);
		System.out.println("Bill: "+calculateBill());
		line();
	}
	
	double calculateBill()
	{
		int bill=0;
		if(unit<0)
		{
			System.out.println("Invalid Bill Input");
			bill=-1;
		}
		else if(unit<=100)
		{
			bill=unit*3;
		}
		else if(unit<=200)
		{
			bill=(unit-100)*5+300;
		}
		else
		{
			bill=(unit-200)*8+800;
		}
		
		return bill;
	}
	
	public static void main(String[] args)
	{
		ElectricityBill eb_1 = new ElectricityBill();
		eb_1.read();
		eb_1.display();
		
		ElectricityBill eb_2 = new ElectricityBill();
		eb_2.read();
		eb_2.display();
		
		ElectricityBill eb_3 = new ElectricityBill();
		eb_3.read();
		eb_3.display();
		
		
	}
}

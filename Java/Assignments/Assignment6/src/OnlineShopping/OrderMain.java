package OnlineShopping;

import java.util.Scanner;

public class OrderMain
{
public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter Order ID: ");
		int ID = s.nextInt();
		
		System.out.println("Enter Order Date: ");
		String date=s.next();
		
		System.out.println("Enter Order Amount: ");
		int amount=s.nextInt();
		
		System.out.println("Enter Delivery Address: ");
		String add=s.next();
		
		System.out.println("Enter Delivery Charges: ");
		int charge = s.nextInt();
		
		System.out.println("Enter Expected Days of Delivery: ");
		int exp = s.nextInt();
		
		DeliveryOrder d =new DeliveryOrder(ID,date,amount,add,charge,exp);
		d.displayOrder();
		s.close();
	}
}

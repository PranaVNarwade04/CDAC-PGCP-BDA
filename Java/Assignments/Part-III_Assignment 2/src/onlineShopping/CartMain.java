package onlineShopping;
import java.util.*;

public class CartMain
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		
		System.out.println("----------------------------------------1st Item------------------------------------------------------------------------------");
		
			System.out.println("Enter Total Amount for this Product : ");
			int total = s.nextInt();
			
			System.out.println("Enter Total Quantity of this Product: ");
			int quantity = s.nextInt();
			
			ShoppingCart s1= new ShoppingCart(quantity,total);
			s1.calculateAverage();
			
			System.out.println("----------------------------------------2nd Item------------------------------------------------------------------------------");
			
			System.out.println("Enter Total Amount for this Product : ");
			total = s.nextInt();
			
			System.out.println("Enter Total Quantity of this Product: ");
			quantity = s.nextInt();
			
			ShoppingCart s2= new ShoppingCart(quantity,total);
			s2.calculateAverage();
			
			s.close();
	}
}

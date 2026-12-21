package onlineShopping;

public class Billing
{
	public static void line()
	{
		System.out.println("------------------------------------------------------------------------------------------------------------------------------");
	}
	
	public static void calculateBill(double price)
	{
		double bill=price;
		System.out.println("Price :"+price);
		System.out.println("Bill for Single Item is:  "+bill);
		line();
	}
	
	public static void calculateBill(double price, int quantity) 
	{
		double bill=price*quantity;
		System.out.println("Price    : "+price);
		System.out.println("Quantity : "+quantity);
		System.out.println("Bill for Multiple Items is:  "+bill);
		line();
	}
	
	public static void calculateBill(double price, int quantity, double discount)
	{
		double bill=price*quantity-discount;
		System.out.println("Price   : "+price);
		System.out.println("Quantity: "+quantity);
		System.out.println("Discount: "+discount);
		System.out.println("Bill for Multiple Items with discount is: "+bill);
		line();
	}
	
}

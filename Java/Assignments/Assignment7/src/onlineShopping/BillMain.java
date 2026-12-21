package onlineShopping;

public class BillMain
{
	public static void main(String[] args)
	{
		
		System.out.println("------------------------1 ITEM------------------------------------------------------");
		Billing.calculateBill(150.5);
		
		System.out.println("------------------------Multiple ITEM------------------------------------------------------");
		Billing.calculateBill(150.5,2);
		
		System.out.println("------------------------Multiple ITEMS with Discount------------------------------------------------------");
		Billing.calculateBill(150.5,2,51);
		
	}
}

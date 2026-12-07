package OnlineShopping;

public class DeliveryOrder extends Order
{
	String address;
	int charges;
	int expectedDays;
	
	// constructor
	public DeliveryOrder(int ID, String date, int amount, String address, int charges, int expectedDays)
	{
		super(ID, date, amount);
		this.address = address;
		this.charges = charges;
		this.expectedDays = expectedDays;
	}
	
	public static void totalCost(int amount,int charge)
	{
		int total = amount+charge;
		System.out.println("Total Amount: "+total);
	}
	
	public void displayOrder()
	{
		
		super.displayOrder();
		super.line();
		System.out.println("--------------------------------------------------DELIVERY DETAILS---------------------------------------------------------");
		System.out.println("Delivery Addres  : "+address);
		System.out.println("Delivery Charges : "+charges);
		System.out.println("Expected Days    : "+expectedDays);
		totalCost(amount,charges);
		super.line();
	}
	
	

}

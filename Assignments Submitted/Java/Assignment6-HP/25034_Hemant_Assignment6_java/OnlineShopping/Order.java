package OnlineShopping;

public class Order
{
	int ID;
	String date;
	int amount;

	public Order(int ID,String date,int amount)
	{
		this.ID=ID;
		this.date=date;
		this.amount=amount;
	}
	
	public void displayOrder()
	{
		System.out.println("-----------------------------------------------------ORDER DETAILS-----------------------------------------------------------------");
		System.out.println("Order ID: "+ ID);
		System.out.println("Order Date: "+ date);
		System.out.println("Order Amount: "+ amount);
	}
	
	public static void line()
	{
		System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
}

//------------------------------------------------------------------------------------------------------------------------------------------------------------

//Problem 1: Online Shopping Order Management
//Type: Simple Inheritance
//Develop a Java application for an online shopping system to manage customer orders.
//Create a base class Order with order ID, order date, and order amount.
//Include a method to display the order details.
//Create a derived class DeliveryOrder that inherits Order and includes delivery address,
//delivery charges, and expected delivery days.
//Requirements:
//1.	Initialize the order and delivery details using constructors.
//2.	Calculate the total payable amount by adding delivery charges to the order amount.
//3.	Display the complete order details, including the delivery information and total payable amount.
//4.	Demonstrate how the derived class reuses the properties and methods of the base class.

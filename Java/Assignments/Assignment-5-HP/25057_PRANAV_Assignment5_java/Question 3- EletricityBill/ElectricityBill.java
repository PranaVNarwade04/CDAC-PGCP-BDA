
//Problem 3: Electricity Bill Management
//Create a class ElectricityBill to store consumer number, consumer name, units consumed, and cost per unit.
//Requirements:
//1.	Use a parameterized constructor to initialize all consumer details.
//2.	Use a static variable consumerCount to count the total number of consumers created.
//3.	Use another static variable electricityBoard to store the common electricity board name shared by all consumers.
//4.	Create an array of 5 ElectricityBill objects.
//5.	Calculate and display the electricity bill for each consumer using the formula:
//Electricity Bill = Units Consumed × Cost Per Unit. 6. Display all consumer details, electricity bills, the electricity board name, and the total number of consumers created.

public class ElectricityBill
{   //non-static 
	int Cus_num;
	String Cus_name;
	float Cus_unit;
	float Cus_price;
	float bill;
	
	//static variable
	static int Cust_Count;
	static String Board_Name;
	
	// Parameterized constructor
	
	public ElectricityBill(int Cus_num, String Cus_name, float Cus_unit, float Cus_price,float bill)
	{
		this.Cus_num=Cus_num;
		this.Cus_name=Cus_name;
		this.Cus_unit=Cus_unit;
		this.Cus_price=Cus_price;
		this.bill=bill;
		
		System.out.println("object created and added successfully");
	}
	

}

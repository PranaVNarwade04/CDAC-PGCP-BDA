package vehicleRental;

public class Vehicle
{
	int RNo;
	String brand;
	int rate ;
	
	public Vehicle(int RNo, String brand, int rate) {
		super();
		this.RNo = RNo;
		this.brand = brand;
		this.rate = rate;
	}

	public void displayDetails()
	{
		System.out.println("<=============================================================VEHICLES BASIC DETAILS=============================================================>");
		System.out.println("RNo of Vehicle                        : "+RNo);
		System.out.println("Brand of Vehicle                      : "+brand);
		System.out.println("Rental rate per day                   : "+rate);
	}
	
	public static void line()
	{
		System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------");
	}

}



//---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//Create a base class Vehicle with vehicle registration number, brand, and rental rate per day. Include a method to display common vehicle details.
//Create two derived classes:
//•	CarRental: Add the number of seats and driver charges per day.
//•	BikeRental: Add engine capacity in CC and helmet charges.
//Requirements:
//1.	Initialize the vehicle and rental details using constructors.
//2.	In CarRental, calculate the rental amount for a specified number of days, including driver charges.
//3.	In BikeRental, calculate the rental amount for a specified number of days, including helmet charges.
//4.	Display the vehicle details and the total rental amount for each type.
//5.	Demonstrate how both derived classes inherit common properties and methods from Vehicle.


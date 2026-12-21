package vehicleRental;
import java.util.Scanner;

public class MainRental
{
	public static void main(String[] args) {
		
	
	Scanner s = new Scanner(System.in);
	
	System.out.println("Enter No. of RNo required: ");
	int RNo = s.nextInt();
	
	System.out.println("Enter Vehicle brand: ");
	String brand=s.next();
	
	System.out.println("Enter Daily Rate of Vehicle: ");
	int rate=s.nextInt();
	
	
	System.out.println("Enter the Number of Seats in Car: ");
	int seat= s.nextInt();
	
	System.out.println("Enter the Driver Charges of Car: ");
	int Dcharges=s.nextInt();
	
	System.out.println("Enter the Engine Capacity CC : ");
	int CC=s.nextInt();
	
	System.out.println("Enter the Helmet Charges of Bike: ");
	int hcharges = s.nextInt();

	System.out.println("Enter the Number of Days for which Vehicle is Rented for: ");
	int days = s.nextInt();
	
	CarRental c = new CarRental(RNo,brand,rate,seat,Dcharges);
	c.displayDetails();
	c.rentalAmount(days);
	
	BikeRental b = new BikeRental(RNo,brand,rate,CC,hcharges);
	b.displayDetails();
	b.rentalAmount(days);
	
	s.close();
	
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
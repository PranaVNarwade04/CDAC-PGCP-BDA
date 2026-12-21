package vehicleManufacturing;
public class Vehicle
{
	int ID;
	String brand;
	int year;
	
	public Vehicle(int ID,String brand,int year)
	{
		this.ID=ID;
		this.brand=brand;
		this.year=year;
	}
	
	public static void line()
	{
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
	public void displayDetails()
	{
		System.out.println("<=============================================================VEHICLES DETAILS=============================================================>");
		System.out.println("ID of Vehicle                        : "+ID);
		System.out.println("Brand of Vehicle                     : "+brand);
		System.out.println("Year of Manufacturing in YYYY format : "+year);
	}
	
	public void CalAge()
	{
		int age = 2026-year;
		System.out.println("Age of Vehicle: "+age+" years");
	}


}

//--------------------------------------------------------------------------------------------------------------------------------------------------------------------

// Type: Multilevel Inheritance
//Develop a Java application for an automobile company to maintain vehicle details and manage electric vehicle specifications.
//Create the following inheritance hierarchy:
//•	Class Vehicle: Store vehicle ID, brand, and manufacturing year. Include a method to display the basic vehicle details.
//•	Class MotorVehicle: Inherit Vehicle and add engine capacity (CC) and fuel type.
//•	Class ElectricVehicle: Inherit MotorVehicle and add battery capacity (kWh), driving range (km), and charging time (hours).
//Requirements:
//1.	Initialize the vehicle details using constructors in all three classes.
//2.	Calculate and display the age of the vehicle using the manufacturing year.
//3.	Display the complete vehicle details, including engine, fuel, battery, driving range, and charging information.
//4.	Calculate and display the estimated energy consumption per kilometre using battery capacity and driving range.
//5.	Demonstrate multilevel inheritance by accessing the properties and methods of both parent classes through an ElectricVehicle object.

package vehicleRental;

public class CarRental extends Vehicle
{
	int seats;
	int Dcharges;
	
	public CarRental(int rNo, String brand, int rate, int seats, int Dcharges)
	{
		super(rNo, brand, rate);
		this.seats = seats;
		this.Dcharges = Dcharges;
	}
	
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("<=============================================================CAR RENTAL DETAILS=============================================================>");
		System.out.println("Seats in Car                          : "+seats);
		System.out.println("Charges of Driver per day             : "+Dcharges);
		Vehicle.line();
	}
	
	public void rentalAmount(int days)
	{
		int amount = rate*days+Dcharges;
		System.out.println("Car Rental Price for "+days+ "is: "+amount);
		Vehicle.line();
	}
	
}

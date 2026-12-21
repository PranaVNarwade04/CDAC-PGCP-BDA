package vehicleRental;

public class BikeRental extends Vehicle
{
	int hCharges;
	int CC;
	
	public BikeRental(int rNo, String brand, int rate, int hCharges, int CC) {
		super(rNo, brand, rate);
		this.hCharges = hCharges;
		this.CC = CC;
	}
	
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("<=============================================================B RENTAL DETAILS=============================================================>");
		System.out.println("Engine capacity                       : "+CC);
		System.out.println("Charges of helmet per day             : "+hCharges);
		Vehicle.line();
	}
	
	public void rentalAmount(int days)
	{
		int amount = rate*days+hCharges;
		System.out.println("Bike Rental Price for "+days+ "are: "+amount);
		Vehicle.line();
	}
	
	
}

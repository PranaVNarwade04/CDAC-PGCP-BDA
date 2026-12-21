package vehicleManufacturing;

public class MotorVehicle extends Vehicle
{
	int CC;
	String FuelType;
	
	public MotorVehicle(int ID, String brand, int year, int CC, String FuelType) {
		super(ID, brand, year);
		this.CC = CC;
		this.FuelType = FuelType;
	}
	
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("<=============================================================Engine DETAILS=============================================================>");
		System.out.println("Engine Capacity  : "+CC);
		System.out.println("Fuel Type        : "+FuelType);
	}
	
	
}

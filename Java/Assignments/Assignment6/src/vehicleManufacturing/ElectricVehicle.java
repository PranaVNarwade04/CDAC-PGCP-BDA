package vehicleManufacturing;

public class ElectricVehicle extends MotorVehicle
{
	int battery;
	int range;
	float cTime;
	
	public ElectricVehicle(int ID, String brand, int year, int CC, String FuelType, int battery, int range,float cTime)
	{
		super(ID, brand, year, CC, FuelType);
		this.battery = battery;
		this.range = range;
		this.cTime = cTime;
	}
	
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("<=============================================================ELECTRICAL DETAILS=============================================================>");
		System.out.println("Engine battery capacity (kWh) : "+battery);
		System.out.println("Driving range (km)            : "+range);
		System.out.println("Charging Time (hours)         : "+cTime);
	}
	
	public void esti_Energy()
	{
		float energy=battery/range;
		System.out.println("Energy consumed per Km by Vehicle is: "+energy);
	}
	
}
	

package vehicleManufacturing;
import java.util.Scanner;

public class VehicleMain
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter Vehicle ID: ");
		int ID = s.nextInt();
		
		System.out.println("Enter Vehicle brand: ");
		String brand=s.next();
		
		System.out.println("Enter Vehicle Manufacturing year: ");
		int year=s.nextInt();
		
		System.out.println("Enter the Engine Capacity CC : ");
		int CC=s.nextInt();
		
		System.out.println("Enter FuelType: ");
		String FuelType = s.next();
		
		System.out.println("Battery Capacity in kWh : ");
		int battery = s.nextInt();
		
		System.out.println("Enter Range of Vehicle in KM : ");
		int range = s.nextInt();
		
		System.out.println("Enter the Charging time of Vehicle in HOURS : ");
		float cTime = s.nextFloat();
		
		ElectricVehicle ev =new ElectricVehicle(ID,brand,year,CC,FuelType,battery,range,cTime);
		
		Vehicle.line();
		ev.displayDetails();
		
		Vehicle.line();
		ev.esti_Energy();
		
		Vehicle.line();
		ev.CalAge();
		
		s.close();
	}
	

}

 

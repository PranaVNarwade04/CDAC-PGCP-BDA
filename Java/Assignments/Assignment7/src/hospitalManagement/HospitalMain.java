package hospitalManagement;
import java.util.Scanner;

public class HospitalMain
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Welcome to Hospital Doctor-Patient Data");
		
		Doctor d1 = new Doctor(1,"Rajiv","Neurologist");
		Doctor d2 = new Doctor(2,"Ganesh","Cardiologist");
		
		Patient p1 = new Patient(1001,"Pranav",d1);
		Patient p2 = new Patient(1002,"Rushi",d2);
		Patient p3 = new Patient(1003,"Snehit",d2);
		
		System.out.println("-----------------------------Patient 1 Details-----------------------------------------");
		p1.displayDetials();
		
		System.out.println("-----------------------------Patient 2 Details-----------------------------------------");
		p2.displayDetials();
		
		System.out.println("-----------------------------Patient 3 Details-----------------------------------------");
		p3.displayDetials();
		
		s.close();
		
	}
}

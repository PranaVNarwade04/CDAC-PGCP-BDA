package hospitalBilling;

// Base Class 
public class Patient
{
	int ID;
	String name;
	int charges;
	
	
	public Patient(int ID, String name, int charges)
	{
		this.ID = ID;
		this.name = name;
		this.charges = charges;
	}
	
	public void PatientDetails()
	{
		System.out.println("<=============================================================  PATIENT DETAILS  =============================================================>");
		System.out.println("Patient ID            : "+ID);
		System.out.println("Name of Patinet       : "+name);
		System.out.println("Charges of Patient    : "+charges); 
	}
	
	public static void line()
	{
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
	
}
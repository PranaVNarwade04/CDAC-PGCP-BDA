package hospitalBilling;

public class InPatient extends Patient
{
	int consultationCharge;
	int roomCharge ;
	int admissionPeriod;
	int medicineCharge ;
	
	public InPatient(int ID, String name, int charges, int consultationCharge, int roomCharge,int admissionPeriod, int medicineCharge) {
		super(ID, name, charges);
		this.consultationCharge = consultationCharge;
		this.roomCharge = roomCharge;
		this.admissionPeriod=admissionPeriod;
		this.medicineCharge = medicineCharge;
	}
	
	public void PatientDetails()
	{	
		super.PatientDetails();
		System.out.println("<=============================================================IN DETAILS=============================================================>");
		System.out.println("Consultation Charges      : "+consultationCharge);
		System.out.println("Room Charge               : "+roomCharge);
		System.out.println("Admission Period          : "+admissionPeriod);
		System.out.println("Medicine Charge           : "+medicineCharge); 
		
	}
	
	public void CalculateBill()
	{
		int bill = medicineCharge + (roomCharge*admissionPeriod) + consultationCharge;
		System.out.println("Total In Bill : "+bill);
	}
}





//1.	Initialize the patient details and billing information using constructors.
//2.	In InPatient, calculate the total bill by adding consultation charges, room charges for the admission period, and medicine charges.
//3.	In OutPatient, calculate the total bill by adding consultation charges, laboratory charges, and prescribed medicine charges.
//4.	Display the complete patient details and the total bill for each category.
//5.	Demonstrate hierarchical inheritance by creating objects of both derived 

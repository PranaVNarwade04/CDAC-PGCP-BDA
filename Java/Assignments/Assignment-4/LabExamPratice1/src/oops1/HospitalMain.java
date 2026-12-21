package oops1;

public class HospitalMain
{
	public static void main(String[] args)
	{
		Patient p1 = new Patient(100,"Snehit",1000);
		
		InPatient ip1= new InPatient(101,"Pranav",1200,2,2500);
		InPatient ip2= new InPatient(102,"Anish",1350,3,1000);
		
		OutPatient op1= new OutPatient(103,"Abhishek",900,1000,500);
		OutPatient op2= new OutPatient(104,"Prajyot",5000,1200,500);
		
		p1.displayPatientDetails();
		
		ip1.displayPatientDetails();
		ip2.displayPatientDetails();
		
		op1.displayPatientDetails();
		op2.displayPatientDetails();
	}
}

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

//4. Main Execution Class: HospitalMain
//
//Create one standard Patient object. Call their display and bill calculation methods.
//
//Create one InPatient object. Call their display and bill calculation methods.
//
//Create two OutPatient objects (give one a total above ₹5,000 to trigger the discount, and one below ₹5,000). Call their display and bill calculation methods.
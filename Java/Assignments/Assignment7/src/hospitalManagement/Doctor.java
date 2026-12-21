package hospitalManagement;

public class Doctor
{
	int ID;
	String name;
	String specialization;
	
	public Doctor(int ID, String name, String specialization)
	{
		this.ID = ID;
		this.name = name;
		this.specialization = specialization;
	}
	
	public static void line()
	{
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------");
	}
	
	public void displayDetials()
	{
		System.out.println("================================Doctor Detials======================================");
		System.out.println("Doctor ID      : "+ID);
		System.out.println("Doctor Name    : "+name);
		System.out.println("Specialization : "+specialization);
		line();
	}
	
	
}


//Concept: Has-A Relationship (Composition)
//Develop a Java application to manage hospital patient details and their assigned doctors.
//Create a class Doctor with doctor ID, doctor name, and specialization. Create a class Patient with patient ID, patient name, and a Doctor object to represent the doctor assigned to the patient.
//Requirements:
//1.	Initialize doctor and patient details using constructors.
//2.	Establish a Has-A relationship by including a Doctor object as a member of the Patient class.
//3.	Display the patient details along with the assigned doctor's details.
//4.	Create multiple patient objects and demonstrate how different patients can be associated with doctor objects.

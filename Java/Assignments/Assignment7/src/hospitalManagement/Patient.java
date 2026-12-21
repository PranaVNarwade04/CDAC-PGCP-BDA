package hospitalManagement;

public class Patient
{
	int ID;
	String name;
	
	// Establishing has a relationship using doctor type object as Instance variable and in constructor
	Doctor doc;
	
	public Patient(int ID, String name, Doctor doc)
	{
		this.ID = ID;
		this.name = name;
		this.doc = doc;
	}

	public void displayDetials()
	{
		System.out.println("================================Patient Detials======================================");
		System.out.println("Doctor ID      : "+ID);
		System.out.println("Doctor Name    : "+name);
		doc.displayDetials();
	}
}

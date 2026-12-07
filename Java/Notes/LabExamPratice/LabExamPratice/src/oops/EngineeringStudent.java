package oops;

public class EngineeringStudent extends Student
{
	String specialization;
	double labfee;
	
	public EngineeringStudent(int studentId, String studentName, double baseTuitionFee, String specialization,
			double labfee)
	{
		super(studentId, studentName, baseTuitionFee);
		this.specialization = specialization;
		this.labfee = labfee;
	}

//-------------------------------------------------------------------------------------------------------------------------
	@Override
	public double calculateTotalFee()
	{
		return labfee+baseTuitionFee;
	}

//-------------------------------------------------------------------------------------------------------------------------	
	
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("------------------------------------------------Engineering Students Details-------------------------------------------------");
		System.out.println("specialization    :        "+specialization);
		System.out.println("labfee            :        "+labfee);
		System.out.println("Total Fee         :        "+calculateTotalFee());
		line();
	}
}

//-------------------------------------------------------------------------------------------------------------------------

//2. Create a Derived Class: EngineeringStudent
//
//Inherits: Student
//
//Additional Attributes: specialization (String - e.g., "AI & Data Science"), labFees (double).
//
//Constructor: Accept all 5 parameters (ID, Name, Tuition, Specialization, LabFees). Use super() to pass the base details to the parent class.
//
//Method (Overriding): @Override public double calculateTotalFee()
//
//Engineering Logic: Engineering students do not pay the standard library fee. Instead, their total fee is the baseTuitionFee + labFees. Print the specialization, then calculate, print, and return this new total.
//
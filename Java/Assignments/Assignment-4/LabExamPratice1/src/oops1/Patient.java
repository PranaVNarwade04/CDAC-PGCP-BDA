package oops1;

public class Patient
{
	int patientId;
	String patientName;
	double baseConsultationFee;

	public Patient(int patientId, String patientName, double baseConsultationFee)
	{
		this.patientId = patientId;
		this.patientName = patientName;
		this.baseConsultationFee = baseConsultationFee;
	}

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public static void line()
	{
		System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public double calculateTotalBill()
	{
		return baseConsultationFee+500;
	}
	
//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	

	public void displayPatientDetails()
	{
		System.out.println("===========================================Patient Details======================================================");
		System.out.println("Patient Id                   :         "+patientId);
		System.out.println("Patient Name                 :         "+patientName);
		System.out.println("base ConsultationFee         :         "+baseConsultationFee);
		System.out.println("Total Fee                    :         "+calculateTotalBill());
		line();
	}
	
}

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

//Problem: Hospital Patient Billing System
//Type: Hierarchical Inheritance & Method Overriding
//Time Limit: 1 Hour
//
//Common Instructions: Create a base class and two derived classes. Define appropriate instance variables. Use parameterized constructors to initialize data. Create a method in the base class, and override it in both derived classes to demonstrate polymorphic behavior. Display the results using a separate main class. Hardcode the object creation (do not use a Scanner).
//
//1. Create a Base Class: Patient
//
//Attributes: patientId (int), patientName (String), baseConsultationFee (double).
//
//Constructor: A parameterized constructor to initialize all three details.
//
//Method 1: displayPatientDetails() to print the ID, Name, and Base Consultation Fee.
//
//Method 2: calculateTotalBill()
//
//Base Logic: A standard walk-in patient just pays the baseConsultationFee plus a flat ₹500 standard registration fee. Print and return this total amount.



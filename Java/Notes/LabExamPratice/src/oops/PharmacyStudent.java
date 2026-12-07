package oops;

public class PharmacyStudent extends Student
{
	int hospitalDutyHours;
	double clinicalFees;
	
	public PharmacyStudent(int studentId, String studentName, double baseTuitionFee, int hospitalDutyHours,
			double clinicalFees)
	{
		super(studentId, studentName, baseTuitionFee);
		this.hospitalDutyHours = hospitalDutyHours;
		this.clinicalFees = clinicalFees;
	}
	
//-------------------------------------------------------------------------------------------------------------------------
	@Override
	public double calculateTotalFee()
	{
		if(hospitalDutyHours>100)
		{
			int discount=5000;
			System.out.println("Hospital Duty Hours :        "+hospitalDutyHours);
			System.out.println("Discount            :        "+discount);
			return clinicalFees+baseTuitionFee-5000;
		}
		else
		{
			return clinicalFees+baseTuitionFee;
		}
		
	}
	
//-------------------------------------------------------------------------------------------------------------------------	
	
	public void displayDetails()
		{
			super.displayDetails();
			System.out.println("------------------------------------------------Pharmacy Students Details-------------------------------------------------");
			System.out.println("hospitalDutyHours :        "+hospitalDutyHours);
			System.out.println("clinicalFees      :        "+clinicalFees);
			System.out.println("Total Fee         :        "+calculateTotalFee());
			super.line();
	}	
}

//3. Create a Derived Class: PharmacyStudent
//
//Inherits: Student
//
//Additional Attributes: hospitalDutyHours (int), clinicalFees (double).
//
//Constructor: Accept all 5 parameters. Use super() to pass the base details to the parent class.
//
//Method (Overriding): @Override public double calculateTotalFee()
//
//Pharmacy Logic: Pharmacy students pay the baseTuitionFee + clinicalFees. However, if their hospitalDutyHours are greater than 100, they get a ₹5,000 discount on their total fee. Print the duty hours, then calculate, print, and return this specific total.
//

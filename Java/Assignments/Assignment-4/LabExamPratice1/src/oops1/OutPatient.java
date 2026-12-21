package oops1;

public class OutPatient extends Patient
{
	double labTestCharges;
	double medicineCharges;
	
	public OutPatient(int patientId, String patientName, double baseConsultationFee, double labTestCharges,
			double medicineCharges)
	{
		super(patientId, patientName, baseConsultationFee);
		this.labTestCharges = labTestCharges;
		this.medicineCharges = medicineCharges;
	}

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	@Override
	public double calculateTotalBill()
	{
		double bill= baseConsultationFee + labTestCharges + medicineCharges;
		if(bill>5000)
		{
			return bill-500;
		}
		else
		{
			return bill;
		}
	}
	
//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	
	
	public void displayPatientDetails()
	{
		super.displayPatientDetails();
		System.out.println("=========================================Out Patient Details======================================================");
		System.out.println("Medicine Charges             :         "+medicineCharges);
		System.out.println("Lab TestCharges              :         "+labTestCharges);
		System.out.println("Total In Fee                 :         "+calculateTotalBill());
		line();
	}
	
}

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

//3. Create a Derived Class: OutPatient
//
//Inherits: Patient
//
//Additional Attributes: labTestCharges (double), medicineCharges (double).
//
//Constructor: Accept all 5 parameters. Initialize accordingly.
//
//Method: Override calculateTotalBill()
//
//OutPatient Logic: Outpatients pay the baseConsultationFee + labTestCharges + medicineCharges (no registration fee). However, if their total calculated bill exceeds ₹5,000, apply a flat ₹500 discount to the final amount. Print the lab and medicine charges, then calculate, print, and return this specific total.
//
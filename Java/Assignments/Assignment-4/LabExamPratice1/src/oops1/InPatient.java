package oops1;

public class InPatient extends Patient
{
	int daysAdmitted;
	double dailyRoomCharge;
	
	public InPatient(int patientId, String patientName, double baseConsultationFee, int daysAdmitted,
			double dailyRoomCharge)
	{
		super(patientId, patientName, baseConsultationFee);
		this.daysAdmitted = daysAdmitted;
		this.dailyRoomCharge = dailyRoomCharge;
	}

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	
	
	@Override
	public double calculateTotalBill()
	{
		return baseConsultationFee+(daysAdmitted*dailyRoomCharge);
	}

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void displayPatientDetails()
	{
		super.displayPatientDetails();
		System.out.println("=========================================In Patient Details======================================================");
		System.out.println("Number of days Admitted      :         "+daysAdmitted);
		System.out.println("daily RoomCharge             :         "+dailyRoomCharge);
		System.out.println("Total In Fee                    :      "+calculateTotalBill());
		line();
	}
	
}

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

//2. Create a Derived Class: InPatient
//
//Inherits: Patient
//
//Additional Attributes: daysAdmitted (int), dailyRoomCharge (double).
//
//Constructor: Accept all 5 parameters. Initialize accordingly.
//
//Method: Override calculateTotalBill()
//
//InPatient Logic: Admitted patients do not pay the ₹500 registration fee. Their total bill is the baseConsultationFee plus the total room charges (daysAdmitted multiplied by dailyRoomCharge). Print the days admitted and daily charge, then calculate, print, and return the new total.
//
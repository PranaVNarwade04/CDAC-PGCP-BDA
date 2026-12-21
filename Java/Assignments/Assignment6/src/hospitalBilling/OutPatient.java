package hospitalBilling;

public class OutPatient extends Patient
{
	int ConsultationCharge; 
	int laboratoryCharge;
	int prescribedCharge;
	
	public OutPatient(int ID, String name, int charges, int ConsultationCharge, int laboratoryCharge,int prescribedCharge)
	{
		super(ID, name, charges);
		this.ConsultationCharge = ConsultationCharge;
		this.laboratoryCharge = laboratoryCharge;
		this.prescribedCharge = prescribedCharge;
	}
	
	public void PatientDetails()
	{	
		super.PatientDetails();
		System.out.println("<=============================================================OUT DETAILS=============================================================>");
		System.out.println("Consultation Charges       : "+ConsultationCharge);
		System.out.println("Laboratory Charge          : "+laboratoryCharge);
		System.out.println("Prescribed Medicine Charge : "+prescribedCharge); 
	}
	
	public void CalculateBill()
	{
		int bill = prescribedCharge + laboratoryCharge + ConsultationCharge;
		System.out.println("Total Out Bill : "+bill);
	}
	
}


	

package hospitalBilling;

import java.util.Scanner;

public class PatientMain
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter Patient ID: ");
		int ID = s.nextInt();
		
		System.out.println("Enter Patient Name: ");
		String name=s.next();
		
		System.out.println("Enter Charges of Patient: ");
		int charges=s.nextInt();
		
		System.out.println("Enter IN consultation Charge: ");
		int consultationCharge=s.nextInt();
		
		System.out.println("Enter room Charge: ");
		int roomCharge = s.nextInt();
		
		System.out.println("Enter Admission Period: ");
		int admissionPeriod = s.nextInt();
		
		System.out.println("Enter the medicine Charge: ");
		int medicineCharge = s.nextInt();
		
		System.out.println("Enter the OUT consultation Charge: ");
		int ConsultationCharge = s.nextInt();
		
		System.out.println("Enter laboratory Charge: ");
		int laboratoryCharge = s.nextInt();
		
		System.out.println("Enter the prescribedCharge: ");
		int prescribedCharge = s.nextInt();
		
		InPatient ip = new InPatient(ID,name,charges,consultationCharge,roomCharge,admissionPeriod,medicineCharge);
		ip.PatientDetails();
		Patient.line();
		ip.CalculateBill();
		Patient.line();
		
		OutPatient op = new OutPatient(ID,name,charges,ConsultationCharge,laboratoryCharge,prescribedCharge);
		op.PatientDetails();
		Patient.line();
		op.CalculateBill();
		Patient.line();
		
		s.close();
	}
}

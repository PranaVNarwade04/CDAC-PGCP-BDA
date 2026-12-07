package Abstraction;

public class HospitalMain {
	
	public static void main(String[] args) {
		Patient p1 = new InPatient(101,"rahul",15);
		Patient p2 = new OutPatient(102,"Priya",19,985);
		
		
		System.out.println("---Inpatient Details----");
		p1.displayPatientDetails();
		System.out.println("Calculated Bill :"+p1.calculateBill());
		System.out.println("---Outpatient Details----");
		p2.displayPatientDetails();
		System.out.println("Calculated Bill :"+p2.calculateBill());
	
	
	}

}

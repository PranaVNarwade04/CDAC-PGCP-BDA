package Abstraction;

public abstract class Patient {
	int patientId;
	String patientName;
	int noOfDays;
	public Patient(int patientId, String patientName, int noOfDays) {
		
		this.patientId = patientId;
		this.patientName = patientName;
		this.noOfDays = noOfDays;
	}
	
	abstract double calculateBill();
	
	void displayPatientDetails(){
		System.out.println("Patient ID : "+patientId);
		System.out.println("Patient Name :"+ patientName);
		System.out.println("No Of Days : "+noOfDays );
		
		
	}
	
}

package Assignment_7;

public class Patient {
	int patientID;
	String patientName;
	Doctor doctor;
	
	public Patient(int patientID, String patientName,Doctor doctor) {
		super();
		this.patientID = patientID;
		this.patientName = patientName;
		this.doctor =doctor;
	}
	
	void displayPatient(){
		System.out.println("Patient ID : "+patientID);
		System.out.println("Patient Name : "+patientName);
		
		System.out.println("--- Assigned Doctor Details ---");
		doctor.displayDoctor();
		
	}
}

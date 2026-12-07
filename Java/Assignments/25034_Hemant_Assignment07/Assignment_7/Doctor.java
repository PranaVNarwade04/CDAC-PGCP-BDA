package Assignment_7;



public class Doctor {
	
	int doctorID;
	String doctorName;
	String spec;
	public Doctor(int doctorID, String doctorName, String spec) {
//		super();
		this.doctorID = doctorID;
		this.doctorName = doctorName;
		this.spec = spec;
	}
	
	void displayDoctor() {
		System.out.println("Doctor ID : "+doctorID);
		System.out.println("Doctor Name : "+doctorName);
		System.out.println("Specialization : "+spec);
	}
}

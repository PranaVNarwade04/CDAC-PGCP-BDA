package Assignment_7;

public class DoctorMain {
	
	public static void main(String[] args) {
		
		
		Doctor d1 = new Doctor(101,"Dr.Ravi","Cardiology");
		Doctor d2 = new Doctor(102,"Dr.Priya","Neurology");
		
		 Patient p1 = new Patient(1, "Arun", d1);
	        Patient p2 = new Patient(2, "Kiran", d2);
	        Patient p3 = new Patient(3, "Rahul", d1);
	        
	        
	        p1.displayPatient();
	        p2.displayPatient();
	        p3.displayPatient();
		
	}
}

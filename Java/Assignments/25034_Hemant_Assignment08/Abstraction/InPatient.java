package Abstraction;

public class InPatient extends Patient {
	int perDayCharge = 2500;
	int consultationFee = 1500;
	public InPatient(int patientId, String patientName, int noOfDays) {
		super(patientId, patientName, noOfDays);
//		this.perDayCharge = perDayCharge;
//		this.consultationFee = consultationFee;
	}
	
	double calculateBill() {
		double totalBill = noOfDays * perDayCharge+consultationFee;
		return totalBill;
	}
	

}

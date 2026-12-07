package Abstraction;

public class OutPatient extends Patient {
	double consultationFee = 800;
	double medicineSupplyCharge;
	public OutPatient(int patientId, String patientName, int noOfDays, double medicineSupplyCharge) {
		super(patientId, patientName, noOfDays);
//		this.consultationFee = consultationFee;
		this.medicineSupplyCharge = medicineSupplyCharge;
	}
	@Override
	double calculateBill() {
		double totalBill =  consultationFee + medicineSupplyCharge;
		return totalBill;
	}
	
	
}

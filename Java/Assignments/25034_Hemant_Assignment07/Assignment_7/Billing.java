package Assignment_7;

public class Billing {
	
	void calculateBill(double price) {
		
		
		System.out.println("Total Bill : "+ price);
		
	}
	void calculateBill(double price, int quantity) {
		
		System.out.println("Total Bill : "+price * quantity);
	}
	void calculateBill(double price, int quantity, double discount) {
		
		double discountAmount = (price * quantity)*discount/100;
		System.out.println("Total Bill : "+((price * quantity )- discountAmount));
	}

}

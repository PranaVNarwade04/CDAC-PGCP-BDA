package Interfaces;

public class PaymentMain {
    public static void main(String[] args) {

        Payment p1 = new CreditCardPayment("Rahul Sharma", "1234567890123456", "SBI");

        Payment p2 = new UPIPayment(
            "rahul@upi", "9876543210"
        );

        p1.makePayment(5000);
        System.out.println();

        p2.makePayment(2500);
    }
}
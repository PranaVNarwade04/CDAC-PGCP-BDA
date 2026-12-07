
package Assignment_7;

public class PaymentMain {

    public static void main(String[] args) {

        Payment p;

        CreditCardPayment c = new CreditCardPayment(101, 10000, "CARD123");
        UPIPayment u = new UPIPayment(102, 5000, "UPI456");

        System.out.println("--- Credit Card Payment ---");
        p = c;
        p.processPayment();

        System.out.println("\n--- UPI Payment ---");
        p = u;
        p.processPayment();
    }
}

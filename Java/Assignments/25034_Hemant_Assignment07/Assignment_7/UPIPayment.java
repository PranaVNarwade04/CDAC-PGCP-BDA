
package Assignment_7;

public class UPIPayment extends Payment {

    String upiTransactionReference;

    public UPIPayment(int paymentID, double paymentAmount,
                      String upiTransactionReference) {
        super(paymentID, paymentAmount);
        this.upiTransactionReference = upiTransactionReference;
    }

    @Override
    void processPayment() {
        System.out.println("Payment ID: " + paymentID);
        System.out.println("Payment Amount: " + paymentAmount);
        System.out.println("UPI Transaction Reference: " + upiTransactionReference);
        System.out.println("Transaction Fee: 5.0");
        System.out.println("Total Amount: " + (paymentAmount + 5.0));
    }
}

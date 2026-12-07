
package Assignment_7;

public class BankAccount {

    int accountNumber;
    String accountHolderName;
    double accountBalance;

    public BankAccount(int accountNumber, String accountHolderName, double accountBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.accountBalance = accountBalance;
    }

    // Method 1
    void deposit(double amount) {
        accountBalance = accountBalance + amount;

        System.out.println("Amount Deposited: " + amount);
        System.out.println("Current Balance: " + accountBalance);
    }

    // Method 2
    void deposit(double amount, String transactionReference) {
        accountBalance = accountBalance + amount;

        System.out.println("Amount Deposited: " + amount);
        System.out.println("Transaction Reference: " + transactionReference);
        System.out.println("Current Balance: " + accountBalance);
    }

    // Method 3
    void deposit(double amount, String transactionReference, String depositMode) {
        accountBalance = accountBalance + amount;

        System.out.println("Amount Deposited: " + amount);
        System.out.println("Transaction Reference: " + transactionReference);
        System.out.println("Deposit Mode: " + depositMode);
        System.out.println("Current Balance: " + accountBalance);
    }
}

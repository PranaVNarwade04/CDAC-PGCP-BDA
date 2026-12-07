
package Assignment_7;

public class BankAccountMain {

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(101, "Rahul", 5000.0);

        b1.deposit(1000.0);

        b1.deposit(2000.0, "TXN101");

        b1.deposit(3000.0, "TXN102", "Online Transfer");

        System.out.println("Final Balance: " + b1.accountBalance);
    }
}

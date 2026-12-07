package Interfaces;

public class DeliveryMain {
    public static void main(String[] args) {

        DeliveryService d1 =
            new StandardDelivery(101, "Rahul", 10);

        DeliveryService d2 =
            new ExpressDelivery(102, "Amit", 10);

        System.out.println("Standard Delivery");
        d1.displayDeliveryDetails();

        System.out.println();

        System.out.println("Express Delivery");
        d2.displayDeliveryDetails();
    }
}
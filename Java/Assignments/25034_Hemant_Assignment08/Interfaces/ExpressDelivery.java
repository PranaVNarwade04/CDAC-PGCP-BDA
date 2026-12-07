package Interfaces;

public class ExpressDelivery implements DeliveryService {

    int orderId;
    String customername;
    double distance;

    public ExpressDelivery(int orderId, String customername, double distance) {
        this.orderId = orderId;
        this.customername = customername;
        this.distance = distance;
    }

    @Override
    public double calculateDeliveryCharge(double distance) {
        double bill = (distance * 20) + 50;
        return bill;
    }

    @Override
    public void displayDeliveryDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customername);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Delivery Charge: ₹" +
                           calculateDeliveryCharge(distance));
    }
}
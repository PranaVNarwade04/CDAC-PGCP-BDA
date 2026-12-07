package Interfaces;

public class StandardDelivery implements DeliveryService{
	int orderId;
	String customername;
	double distance;
	public StandardDelivery(int orderId, String customername, double distance) {
//		super();
		this.orderId = orderId;
		this.customername = customername;
		this.distance = distance;
	}
	@Override
	public double calculateDeliveryCharge(double distance) {
		
		return distance * 10;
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
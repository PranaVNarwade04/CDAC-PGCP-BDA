package ticketManagement;

// 1. Implement the Comparable interface for the Ticket type
public class Ticket implements Comparable<Ticket> {
	int ID;
	String name;
	String description;
    
	public Ticket(int ID, String name, String description) {
		this.ID = ID;
		this.name = name;
		this.description = description;
	}
	
	public void displayDetails() {
		System.out.println("Ticket ID  : " + ID);
		System.out.println("Ticket Name: " + name);
		System.out.println("Description: " + description);
	}
	
    // 2. Override the compareTo method to establish priority rules
	@Override
	public int compareTo(Ticket otherTicket) {
        // Ascending order based on ID
        // If you wanted highest ID first, you would swap them: Integer.compare(otherTicket.ID, this.ID)
		return Integer.compare(this.ID, otherTicket.ID);
	}
}
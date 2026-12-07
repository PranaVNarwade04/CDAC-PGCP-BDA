package laptopArrayFileHandling;
import java.io.Serializable;

public class Laptop implements Serializable
{
	int laptopId;
	String brand;
	String processor;
	double price;
	
	public Laptop(int laptopId, String brand, String processor, double price)
	{
		this.laptopId = laptopId;
		this.brand = brand;
		this.processor = processor;
		this.price = price;
	}
	
	public static void line()
	{
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
	public void displayDetails()
	{
		System.out.println("==================================================================================Laptop Details============================================================================");
		System.out.println("Laptop ID            : "+laptopId);
		System.out.println("Laptop Brand         : "+brand);
		System.out.println("Laptop Processor     : "+processor);
		System.out.println("Laptop Price         : "+price);
	}
	
}

//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
/*
Practice Problem: Persistent Laptop Inventory System
Time Target: 1.5 Hours

Scenario: You are building an inventory system for a tech store. To ensure data is never lost, the program must load existing laptops from a .dat file when it starts, perform all CRUD operations in memory using an ArrayList, and save the updated list back to the file only when the user chooses to exit.

1. The Model: Laptop.java

Attributes: laptopId (int), brand (String), processor (String), price (double).

Requirements:

Create a parameterized constructor.

Create a displayLaptop() method.

Implement the Serializable interface.

2. The Operations: InventoryManager.java

Attributes: ArrayList<Laptop> inventory = new ArrayList<>(); and String fileName = "laptopData.dat";.

File I/O Methods:

loadData(): Use ObjectInputStream to read the file into your inventory ArrayList. If a FileNotFoundException occurs (which it will on the very first run), print "No existing data found. Starting fresh." and catch it gracefully so the program doesn't crash.

saveData(): Use ObjectOutputStream to write the entire inventory ArrayList back to laptopData.dat.

CRUD Methods:

addLaptop(Scanner s): Take input for ID, brand, processor, and price. Create a Laptop object, add it to inventory, and print a success message.

viewAllLaptops(): Iterate through inventory and call displayLaptop(). Calculate and print the total combined price of all laptops.

deleteLaptop(Scanner s): Prompt for a lapt
opId and remove it from inventory. Use a boolean flag to print whether the deletion was successful or if the ID was not found.

3. The Execution: InventoryMain.java

Instantiate the InventoryManager and Scanner.

Step 1: Call manager.loadData() immediately so previous session data loads into RAM.

Step 2: Display a while(true) menu:

Add New Laptop

View All Laptops

Delete Laptop by ID

Save & Exit

Step 3: When the user selects Option 4, you must call manager.saveData() right before your break; statement.
*/
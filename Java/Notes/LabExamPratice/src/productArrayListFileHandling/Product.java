package productArrayListFileHandling;
import java.io.*;

public class Product implements Serializable
{
	int id;
	String name;
	double price;
	
	public Product(int id, String name, double price)
	{
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	public static void line()
	{
		System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
	public void displayDetails()
	{
		System.out.println("==================================================================Products Details=================================================================");
		System.out.println("Product ID: "+id);
		System.out.println("Product Name:"+name);
		System.out.println("Product Price:"+price);
		line();
	}	
}
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	


/*
 PRACTICE PROBLEM 1: Object-Based File Read and Write (Using ArrayList)
 * 
 * Problem Statement:
 * Create a Product class with the following properties:
 * - id (int)
 * - name (String)
 * - price (double)
 * 
 * Write a Java program to create three Product objects, add them to an ArrayList, 
 * and store the entire list in a file named products.dat using ObjectOutputStream.
 * Read the stored ArrayList using ObjectInputStream and display all product details.
 
 * Requirements:
 * 1. Create a Product class implementing Serializable.
 * 2. Create a parameterized constructor and a display() method.
 * 3. Create an ArrayList<Product> and add 3 hardcoded products to it.
 * 4. Write the ArrayList into products.dat in a single operation.
 * 5. Read the ArrayList from the file back into a new list.
 * 6. Iterate through the read list, display each product, and calculate/print 
 *    the total combined price.
 * 7. Handle FileNotFoundException, IOException, and ClassNotFoundException.
 */
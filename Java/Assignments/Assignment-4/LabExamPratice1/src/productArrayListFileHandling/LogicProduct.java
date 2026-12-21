package productArrayListFileHandling;
import java.util.*;
import java.io.*;

public class LogicProduct
{
	public ArrayList <Product> createArray()
	{
		ArrayList <Product> arr = new ArrayList<Product>();
		
		Product p1 = new Product(101,"Laptop",25000);
		Product p2 = new Product(102,"Phone",10000);
		Product p3 = new Product(103,"TV",15000);
		
		arr.add(p1);
		arr.add(p2);
		arr.add(p3);
		
		System.out.println("3 Products Added in Array SuccessFully!");
		Product.line();
		return arr;
	}
//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void calculate(ArrayList <Product> arr)
	{
		double total_Price=0;
		for(Product p:arr)
		{
			total_Price=total_Price+p.price;
		}
		
		System.out.println("Total Price of All Products: "+total_Price);
		Product.line();
	}
	
	
	
	
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	
	public void WriteFile(ArrayList <Product> arr)
	{
		try
		{
		FileOutputStream fos = new FileOutputStream("products.dat");
		ObjectOutputStream oos= new ObjectOutputStream(fos);
		oos.writeObject(arr);
		System.out.println("Object Stored in File:products.dat SUCCESSFULLY!");
		Product.line();
		oos.close();
		}
		
		catch(IOException io)
		{
			System.out.println("File NOT FOUND!");
			Product.line();
		}
		
		
	}

	//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	
	
	public void ReadFile()
	{
		try 
		{
			FileInputStream fos = new FileInputStream("products.dat");
			ObjectInputStream ois= new ObjectInputStream(fos);
			ArrayList <Product> arr= (ArrayList <Product>) ois.readObject();
			calculate(arr);
			
			for(Product p: arr)
			{
				p.displayDetails();
			}
			
			System.out.println("ArrayList of Objects SUCCESSFULLY Read From File: products.dat");
			ois.close();
			Product.line();
		}
		
		catch(IOException io)
		{
			System.out.println("File NOT FOUND!");
			Product.line();
		}
		catch (ClassNotFoundException e)
		{
			e.printStackTrace();
		}
	}
	
}

//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	

package productInventory;

import java.util.Scanner;

public class ProductsMain
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		int index=0;
		String product=null;
		
		String Products[]=ProductInventory.Addproduct();
		System.out.println(" Enter the Product Index: ");
		
		try
		{
			index= s.nextInt();
			product= Products[index];
		}
		
		catch(ArrayIndexOutOfBoundsException ae)
		{
			System.out.println("Index Out Of Bound, Size of Array is: "+Products.length);
			System.out.println("Giving Product at Index=0 :");
			index=0;
			product= Products[index];
		}
		
		catch(Exception e)
		{
			System.out.println("Invalid Input, Please Enter Valid Integer Input : ");
			System.out.println("Giving Product at Index=0                       :");
			index=0;
			product= Products[index];
		}
		
		System.out.println("Product at Index: "+index+" is: "+product);
		ProductInventory.line();
		s.close();
	}
}

//Develop a Java application to maintain product details in an inventory system.
//•	Create a class ProductInventory that stores product names in an array.
//•	Accept a product index and display the corresponding product name.
//•	Handle ArrayIndexOutOfBoundsException if the given index is invalid.
//•	Display an appropriate error message when the requested product does not exist at the specified index.
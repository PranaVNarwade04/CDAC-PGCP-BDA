package productInventory;

import java.util.Scanner; 

public class ProductInventory
{
	public static void line()
	{
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
//--------------------------------------------------------------------------------------------------------------------------------
	
	public static String[] Addproduct()
	{
		Scanner s = new Scanner(System.in);
		String [] Products;
		int size=5;
		
		try {
				System.out.println("Enter the Amount of Products you want to Enter: ");
				size = s.nextInt();
				s.nextLine();
				System.out.println("Array with size: "+size+" is created");
				line();
			}
		
		catch(Exception e)
			{
				System.out.println("Wrong Input, Taking Default size: 5");
				s.nextLine();
				line();
			
			}
		finally 
			{
            	Products = new String[size];
			}
		
		for(int i=0;i<Products.length;i++)
		{
			System.out.println("Enter the Product at: "+i);
			String product= s.next();
			Products[i]=product;
		}
		
		return Products;
	}
	
//--------------------------------------------------------------------------------------------------------------------------------	
}
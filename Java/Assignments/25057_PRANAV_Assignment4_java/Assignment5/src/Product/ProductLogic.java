package Product;
import java.util.Scanner;

public class ProductLogic
{
	
//---------------------------------------------------------------------------------------------------------------------------------------------
	public static void line()
	{
		System.out.println("----------------------------------------------------------------------------------------------------------------------------------");
		
	}
	
//---------------------------------------------------------------------------------------------------------------------------------------------
	
	public ProductBase [] CreateProductArray()
	{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the Name of Store: ");
		ProductBase.storeName = s.next();
		
		ProductBase [] arr = new ProductBase[5];
		
		for(int i=0;i<5;i++)
		{
			System.out.println("-----------------------------------Details of "+(i+1)+"th Product-----------------------------------");
		    s.nextLine();
			
		    System.out.println("Enter the ID of Product: ");
			int ID =  s.nextInt();
			
		    System.out.println("Enter the Name of Product: ");
			String name =  s.next();
			
		    System.out.println("Enter the Price of Product: ");
			float price =  s.nextFloat();
			
		    System.out.println("Enter the Quantity in Stock: ");
			int quantity =  s.nextInt();
			
			float SValue= StockValue(price,quantity);
			
			
			arr[i] = new ProductBase(ID,name,price,quantity,SValue);
		}
		s.close();
		return arr;
	}
	
	
//---------------------------------------------------------------------------------------------------------------------------------------------
	
	public static void displayProducts(ProductBase[] arr)
	{
		System.out.println("<======================================PRODUCT DETAILS=================================================>");
		
		System.out.println("Store Name"+ProductBase.storeName);
		System.out.println("No of Products in Store: "+ProductBase.productCount);
		line();
		
		for (int i=0;i<5;i++)
		{
			System.out.println("Product ID: "+ arr[i].ID);
			System.out.println("Name of Product: "+ arr[i].name);
			System.out.println("Price of Product: "+ arr[i].price);
			System.out.println("Quantity of Product in Store: "+ arr[i].quantity);
			System.out.println("Stock Value of "+arr[i].name+"is: "+arr[i].SValue);
			line();
		}
		
		TotalStock(arr);
		MaxBalance(arr);
	}
	
//---------------------------------------------------------------------------------------------------------------------------------------------
	
	public static float StockValue(float price,int quantity)
	{
		float SValue= price*quantity;
		return SValue;
		
	}
	
//---------------------------------------------------------------------------------------------------------------------------------------------

	
	public static void TotalStock(ProductBase [] arr)
		{
			float TotalValue=0;
			for (int i=0;i<5;i++)
			{
				TotalValue= TotalValue + arr[i].SValue;
			}
			System.out.println("Total Stock Value of "+ProductBase.storeName+ " is: "+TotalValue);
		}

//---------------------------------------------------------------------------------------------------------------------------------------------
		
		public static void MaxBalance(ProductBase [] arr)
		{
			float maxStock=0;
			String maxProduct=null;
			
			for (int i=0;i<5;i++)
			{
				if(maxStock<arr[i].SValue)
				{
					maxStock = arr[i].SValue;
					maxProduct=arr[i].name;
				}
			}
			System.out.println("Product with Maximum Stock Value of: "+maxStock+" is: "+maxProduct);
		}
}

//---------------------------------------------------------------------------------------------------------------------------------------------

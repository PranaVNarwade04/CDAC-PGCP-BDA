package onlineShopping;

public class ShoppingCart
{
	int quantities;
	int tPrice; // instead of prices we took total price
	
	public ShoppingCart(int quantities, int tPrice)
	{
		this.quantities = quantities;
		this.tPrice = tPrice;
	}
	
	public void calculateAverage()
	{
		try
		{
			int avg = tPrice/quantities;
			System.out.println("Average Price= "+avg);
		}
		catch(ArithmeticException  e)
		{
			System.out.println("The Quantities cant be Zero");
		}
		catch(Exception e)
		{
			System.out.println("Something Went Wrong! ");
		}
		
		
	}
}	

//-----------------------------------------------------------------------------------------------------------------------------------------------------------
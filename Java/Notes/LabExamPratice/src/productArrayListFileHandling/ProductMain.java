package productArrayListFileHandling;

import java.util.ArrayList;

public class ProductMain
{
	public static void main(String[] args)
	{
		LogicProduct lp = new LogicProduct();
		ArrayList <Product> arr=lp.createArray();
		
		lp.WriteFile(arr);
		lp.ReadFile();
		
	}
}

//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	

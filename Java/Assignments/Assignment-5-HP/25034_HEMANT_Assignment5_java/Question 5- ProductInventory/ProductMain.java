package Product;

public class ProductMain
{
	public static void main(String[] args)
	{
		ProductLogic pl = new ProductLogic();
		ProductBase [] ArrProduct=pl.CreateProductArray();
		ProductLogic.displayProducts(ArrProduct);
	}
}

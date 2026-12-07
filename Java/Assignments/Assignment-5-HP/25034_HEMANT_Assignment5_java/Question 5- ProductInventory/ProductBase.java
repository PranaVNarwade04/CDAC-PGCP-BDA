package Product;

public class ProductBase
{	
	int ID;
	String name;
	float price;
	int quantity; 
	float SValue;

	static int productCount=0;
	static String storeName ;	

	public ProductBase(int ID,String name,float price,int quantity,float SValue)
	{
		this.ID=ID;
		this.name=name;
		this.price=price;
		this.quantity=quantity;
		this.SValue=SValue;
		productCount++;
	}

}

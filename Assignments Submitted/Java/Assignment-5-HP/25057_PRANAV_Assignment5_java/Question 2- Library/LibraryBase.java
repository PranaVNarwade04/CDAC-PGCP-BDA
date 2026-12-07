package Library;

public class LibraryBase
{
	int ID;
	String title;
	String author;
	int price;
	
	static int bookCount=0 ;
	static String storeName ;

	public LibraryBase(int ID,String title,String author,int price)
	{
		this.ID=ID;
		this.title=title;
		this.author=author;
		this.price=price;
		bookCount++;
	}
}

//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
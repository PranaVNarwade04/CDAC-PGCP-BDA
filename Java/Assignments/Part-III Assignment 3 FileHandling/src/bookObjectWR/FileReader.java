package bookObjectWR;
import java.io.*;

public class FileReader
{
	public void BookReader() throws IOException, ClassNotFoundException
	{
		FileInputStream fis = new FileInputStream("book.dat");
		ObjectInputStream ois = new ObjectInputStream(fis);
		
		Book obj;
		float hPrice=0;
		String hBName = null;
		float tPrice=0;
		// 6.	Find and display the book with the highest price.
		
		try
		{
			while((obj=(Book) ois.readObject())!=null)
			{
				obj.displayDetails();
				tPrice=tPrice+obj.price;
				
				if(obj.price>hPrice)
				{
					hPrice=obj.price;
					hBName=obj.bookName;					
				}
			}
			
			System.out.println("Book with Highest Price is  : "+hBName+" with price="+hPrice);
			System.out.println("Total Price of All books is :"+tPrice);
			Book.line();
		}
		catch(EOFException e)
		{
//			System.out.println("------------------------------------------------End of File--------------------------------------------");
		}
	}
	
}


//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
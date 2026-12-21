package bookObjectWR;

import java.io.Serializable;

public class Book implements Serializable
{
	int bookID;
	String bookName;
	String author;
	float price;
	
	public Book(int bookID,String bookName,String author,float price)
	{
		this.bookID=bookID;
		this.bookName=bookName;
		this.author=author;
		this.price=price;
	}
	
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

	
	public static void line()
	{
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void displayDetails()
	{
		
		System.out.println("Book ID   : "+bookID);
		System.out.println("Book Name : "+bookName);
		System.out.println("Book Author : "+author);
		System.out.println("Book Price : "+price);
		line();
	}
	
}

//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
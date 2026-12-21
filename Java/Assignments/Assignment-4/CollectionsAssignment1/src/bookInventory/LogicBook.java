package bookInventory;

import java.util.*;

public class LogicBook
{
	Scanner s = new Scanner(System.in);
	
	public ArrayList<Book> createArrayList()
{
	System.out.println("Enter the Number of Books you wish to Add: ");
	int numBook = s.nextInt();
	
	ArrayList<Book> al = new ArrayList<>();
	
	for (int i=0;i<numBook;i++)
	{
		Book.line();
		System.out.println("Enter Book id: ");
		int id=s.nextInt();
		System.out.println("Enter book title:  ");
		String title=s.next();
		System.out.println("Enter Author name: ");
		String author =s.next();
		System.out.println("Enter price of book: ");
		int price=s.nextInt();
		
		Book b = new Book(id,title,author,price);
		
		al.add(b);
	}
	
	return al;
}
	
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void displayBookList(ArrayList<Book> al)
	{
		for(Book b: al)
		{
			b.displayBooks();
		}
	}
	
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void searchBook(ArrayList<Book> al,int ID)
	{
		int flag=0;
		
		for(Book b:al)
		{
			if(b.ID==ID)
			{
				b.displayBooks();
				flag=1;
			}
		}
		if(flag==0)
		{
			System.out.println("Book with ID: "+ID+" NOT FOUND...");
		}
		
	}
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	public void updateBook(ArrayList<Book> al,int ID)
	{
		System.out.println("Enter Updated Price of Book: ");
		int newPrice= s.nextInt();
		int flag=0;
		
		for(Book b:al)
		{
			if(b.ID==ID)
			{
				b.price=newPrice;
				flag=1;
				System.out.println("Book with ID: "+ID+" updated with price "+newPrice+" Successfully!");
				b.displayBooks();
			}
		}
		
		if(flag==0)
		{
			System.out.println("Book with ID: "+ID+" NOT FOUND...");
		}
	}
	
	//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void deleteBook(ArrayList<Book> al,int ID)
	{
		int pos = 0;
		int flag=0;
		for(Book b:al)
		{
			if(b.ID==ID)
			{
				pos=al.indexOf(b);
				flag=1;

			}
		}
		
		if(flag==0)
		{
			System.out.println("Book with ID: "+ID+" NOT FOUND...");
		}
		else
		{
			System.out.println("Book with ID: "+ID+" Deleted SUCCESSFULLY");
			al.remove(pos);
		}

	}

//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void totalBooks(ArrayList<Book> al)
	{
		int count=0;
		for(Book b: al)
		{
			count++;
		}
		System.out.println("Total Numbers of Books Are: "+count);
	}
}

//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

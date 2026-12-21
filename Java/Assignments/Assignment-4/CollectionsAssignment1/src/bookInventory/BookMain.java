package bookInventory;
import java.util.*;

public class BookMain 
{
	public static void main(String[] args) 
	{
		Scanner s = new Scanner(System.in);
		
		// Creating ArrayList of Objects of Book Class
		LogicBook lb = new LogicBook();
		ArrayList<Book> al=lb.createArrayList();
		Book.line();
		boolean flag=true;
		
		while(flag)
		
		{
		System.out.println("====================================================================BOOK MANAGEMENT SYSTEM======================================================");
		System.out.println("       MENU:         ");
		System.out.println("1.Display All       :");
		System.out.println("2.Search Book by ID :");
		System.out.println("3.Update Book by ID :");
		System.out.println("4.Delete Book by ID :");
		System.out.println("5.Find Total Books  : ");
		System.out.println("6. EXIT             :");
		
		
		Book.line();
		System.out.println("Enter your Choice: ");
		int Choice=s.nextInt();
	
		switch(Choice) 
		{
		
		case 1:
		{
		// Display Books
		lb.displayBookList(al);
		Book.line();
		continue;
		}
		case 2:
		{
		//Search by ID
		System.out.println("Enter ID of Book to Search: ");
		int id = s.nextInt();
		lb.searchBook(al, id);
		Book.line();
		continue;
		}
		
		case 3 :
		{
		// update book price with id
		System.out.println("Enter ID of Book to Update: ");
		int id = s.nextInt();
		lb.updateBook(al,id );
		Book.line();
		continue;
		}
		
		case 4:
		{
		// delete with ID
		System.out.println("Enter ID of Book to Delete: ");
		int id = s.nextInt();
		lb.deleteBook(al, id);
		Book.line();
		continue;
		}
		
		case 5:
		{
		//Total Books
		lb.totalBooks(al);
		Book.line();
		continue;
		}
		
		case 6:
		{
			System.out.println("......................EXITING.........................");
			flag =false;
			s.close();
		}
		
		
		}
	}
	}
}

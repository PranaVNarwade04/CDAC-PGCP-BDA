package bookInventory;

public class Book
{
	int ID;
	String title;
	String author;
	int price;
	
	public Book(int ID, String title, String author, int price)
	{
		this.ID = ID;
		this.title = title;
		this.author = author;
		this.price = price;
	}
	
	public static void line()
	{
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
	public void displayBooks()
	{
		line();
		System.out.println("ID of Book    : "+ID);
		System.out.println("Title of Book : "+ title);
		System.out.println("Author of book :"+ author);
		System.out.println("price of book : "+ price);
		line();
		
		
	}
	


}






//Problem 4: ArrayList with Objects – Book Inventory Management
//A library maintains details of books available for issue to readers. Each book has a unique book ID, title, author, and price.
//Develop a Java program using an ArrayList<Book> to manage the book inventory.
//Requirements:
//•	Create a Book class with the required data members and a parameterized constructor.
//•	Add multiple book objects to the ArrayList.
//•	Display all books in the inventory.
//•	Search for a book using its book ID.
//•	Update the price of a book using its book ID.
//•	Delete a book using its book ID.
//•	Display the total number of books in the inventory.
//•	Display an appropriate message when the requested book is not found.

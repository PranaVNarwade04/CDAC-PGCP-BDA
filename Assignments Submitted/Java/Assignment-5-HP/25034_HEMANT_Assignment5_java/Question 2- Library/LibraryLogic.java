package Library;

import java.util.Scanner;

public class LibraryLogic
{
//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	public static void line()
	{
		System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	
	
    public LibraryBase[] CreateArray()
    {
    	line();
    	Scanner s = new Scanner(System.in);
        System.out.println("Enter the Name of Book Store: ");
        LibraryBase.storeName = s.next();
        
        LibraryBase[] arr= new LibraryBase [5];
        
        for(int i=0;i<5;i++)
        {
        	System.out.println("\nEnter the Book ID: ");
        	int ID=s.nextInt();
        	
        	System.out.println("\nEnter the Book Title: ");
        	String title=s.next();
        	
        	System.out.println("\nEnter Author Name: ");
        	String author=s.next();
        	
        	System.out.println("\nEnter Price of Book: ");
        	int price=s.nextInt();
             	
        	// Adding objects to Array      	
        	arr[i]=new LibraryBase(ID,title,author,price);
        	

        }
        
   	 s.close();
   	 return arr;
        
    }
 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    
    public static void display(LibraryBase[] arr)
	{ 
		System.out.println("<====================================================================================Book DETAILS====================================================================================>");
		System.out.println("Book Count          :"+LibraryBase.bookCount);
		System.out.println("Name of Book Store  : "+LibraryBase.storeName );
		line();
		
	 for(int i = 0; i <arr.length; i++) {
		 	
		 
		System.out.println("Book     ID :"+ arr[i].ID);
		System.out.println("Book Title  :"+ arr[i].title);
		System.out.println("Author Name :"+ arr[i].author);
		System.out.println("Book Price:"+ arr[i].price);
		line();
	
		
	}
	// method to print Book with max price
	maxPriceBook(arr);
}
//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    
    public static void maxPriceBook(LibraryBase [] arr)
    {
    	int maxPrice=0;
    	String maxBook=null;
    	
    	for(int i=0;i<5;i++)
    	{
    		if(maxPrice<arr[i].price)
    		{
    			maxPrice= arr[i].price;
    			maxBook = arr[i].title;
    		}
    	}
    	System.out.println("Max Book Price is: "+maxPrice+ "of Book Title: "+maxBook);
    }
	 
}

//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
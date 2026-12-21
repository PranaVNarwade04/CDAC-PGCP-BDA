package bookObjectWR;

import java.io.*;
import java.util.*;

public class FileWriter
{
	public void BookWriter() throws IOException
	{
		FileOutputStream f = new FileOutputStream("book.dat");
		ObjectOutputStream o = new ObjectOutputStream(f);
		
		Scanner sc = new Scanner(System.in);
		
		Book.line();
		System.out.println("Enter Number of Books to Create: ");
		int noObj=sc.nextInt();
		
		for(int i=0;i<noObj;i++)
		{
			System.out.println("-------------------------------------------------------------------------Enter the Details of "+(i+1)+" th Book: -------------------------------------------------------------------------------------------");
			
			Book.line();
			System.out.println("Enter the ID of Book  : ");
			int id=sc.nextInt();
			
			System.out.println("Enter the Name of Book: ");
			String name=sc.next();
			
			System.out.println("Enter the Author of Book: ");
			String author=sc.next();
			
			System.out.println("Enter the Price of Book: ");
			float price=sc.nextFloat();
			
			Book b = new Book(id,name,author,price);
			o.writeObject(b);
		}
		
		f.close();
		o.close();
		sc.close();
	}
}

//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

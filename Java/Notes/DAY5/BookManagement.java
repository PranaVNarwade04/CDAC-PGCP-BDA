package com.cdac;

import java.util.Scanner;

public class BookManagement 
{

	public Book[] createArrayofBook()
	{
	Book[] b = new Book[3];
	
	Scanner s = new Scanner(System.in);
	
	for(int i =0;i<3;i++)
	 {
		b[i] = new Book(s.nextInt(),s.next(),s.next(),s.nextFloat());
	 }
	
	
	   return b;
	
	}
	
	public void displayBooks(Book[] b)
	{
		
		for(int i =0;i<3;i++)
		 {
			 b[i].displayBook(); 
		 }
	}

	public void findmaxBook(Book[] b) 
	{
		 float max=b[0].price;
		 int ind = 0;
		 
		 for(int i =0;i<3;i++)
		 {
			if(b[i].price>max)
			{
				max = b[i].price;
				ind = i;
			}
			 
		 }
		
		 System.out.println("------------------------");
		 b[ind].displayBook();
		 System.out.println("max price "+ max);
		 
		  System.out.println(Book.bsname + " " +Book.bcount);
		 
		 
		 
	}
	
	   
}

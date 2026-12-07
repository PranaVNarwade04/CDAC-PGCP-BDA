package com.cdac;

import java.util.ArrayList;
import java.util.Scanner;

public class BookMain
{

	public static void main(String[] args) 
	{
	
		Book b1  = new Book(1001,"c++",300);
		Book b2  = new Book(1002,"java",400);
		Book b3  = new Book(1003,"python",500);
		
       ArrayList<Book> al = new ArrayList<>();
       //add
       
       al.add(b1);
       al.add(b2);
       al.add(b3);
       
       //display
       
       for(Book b :al)
       {
    	   b.displayBook();
       }
       
       //update
       
       Scanner s = new Scanner(System.in);
       System.out.println("enter book id and the price to update"); 
       int bno = s.nextInt();
       float p  = s.nextFloat();
       
       for(Book b :al)
       {
    	   if(b.bookid == bno)
    	   {
    		   b.price = p;
    	   }
       }
       
       System.out.println("---------------------");
       
       
       for(Book b :al)
       {
    	   b.displayBook();
       }
       
       
     //delete
       
       
       
       System.out.println("enter book id delete"); 
         bno = s.nextInt();
         
         int pos=0;
         
         for(Book b :al)
         {
      	   if(b.bookid == bno)
      	   {
      		   pos=al.indexOf(b);
      	   }
         }
		al.remove(pos);
		System.out.println("======================");
		
		
		
	} 
	
	
}

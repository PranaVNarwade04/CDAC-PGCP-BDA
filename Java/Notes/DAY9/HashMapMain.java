package com.cdac;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapMain 
{

	public static void main(String[] args) 
	{
		
		Book b1  = new Book(1001,"c++",300);
		Book b2  = new Book(1002,"java",400);
		Book b3  = new Book(1003,"python",500);
			
		HashMap<Integer ,Book>  hm = new HashMap<>();
		
		hm.put(b1.bookid, b1);
		hm.put(b2.bookid ,b2);
		hm.put(b3.bookid , b3);
		
		
		//iterate
		for( Map.Entry<Integer, Book>  h  :hm.entrySet())
		{
			System.out.print(h.getKey() +" ");
			Book b=h.getValue();
			b.displayBook();
		}
		
		//searach
		System.out.println("------------");
		Book b=hm.get(1003);
		b.displayBook();
		
		//update
		System.out.println("------------");
		Book obj=hm.get(1002);
		         
		obj.price=1000;
		obj.displayBook();
		
		
		//remove
		
		Scanner s = new Scanner(System.in);
		int bno =s.nextInt(); 
		
		hm.remove(bno);
		System.out.println("------------");
		for( Map.Entry<Integer, Book>  h  :hm.entrySet())
		{
			System.out.print(h.getKey() +" ");
			Book ele=h.getValue();
			ele.displayBook();
		}
		

		
	}
	
}

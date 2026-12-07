package com.cdac;

import java.util.HashMap;
import java.util.Map;

public class HashMapMain 
{

	public static void main(String[] args) 
	{
		
		Book b1  = new Book(1001,"c++",300);
		Book b2  = new Book(1002,"java",400);
		Book b3  = new Book(1003,"python",500);
			
		HashMap<Integer ,Book>  hm = new HashMap<>();
		
		hm.put(1, b1);
		hm.put(2, b2);
		hm.put(3, b3);
		
		
		for( Map.Entry<Integer, Book>  h  :hm.entrySet())
		{
			System.out.print(h.getKey() +" ");
			Book b=h.getValue();
			b.displayBook();
		}
		
		System.out.println("------------");
		Book b=hm.get(3);
		b.displayBook();
		
		
		hm.remove(3);
		System.out.println("------------");
		for( Map.Entry<Integer, Book>  h  :hm.entrySet())
		{
			System.out.print(h.getKey() +" ");
			Book obj=h.getValue();
			obj.displayBook();
		}
		

		
	}
	
}

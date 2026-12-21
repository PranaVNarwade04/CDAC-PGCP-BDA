package com.cdac;

import java.util.ArrayList;

public class ArrayListExample
{

	public static void main(String[] args) 
	{
	
		//create 
		
		ArrayList<Integer>  al = new ArrayList<>();
		
		//add
		
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		
		//iterate
		
		for(Integer n:al)
		{
			System.out.println(n);
		}
		
		//update
		System.out.println("----------------");
		
		al.set(2, 100);
		for(Integer n:al)
		{
			System.out.println(n);
		}
		
		//delete
		System.out.println("----------------");
		
		al.remove(2);
		
		for(Integer n:al)
		{
			System.out.println(n);
		}
			
		
		}
		
	}
	
	


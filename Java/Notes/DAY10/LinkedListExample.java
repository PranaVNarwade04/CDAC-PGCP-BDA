package com.cdac;

import java.util.LinkedList;

public class LinkedListExample 
{

	public static void main(String[] args) {
		
		LinkedList<Integer> ll = new LinkedList<>();
		
		//add
		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(40);
		
		//display
		for(Integer ele: ll)
		{
			System.out.println(ele);
		}
		
		//update
		System.out.println("------------------");
		ll.set(3, 90);
		
		for(Integer ele: ll)
		{
			System.out.println(ele);
		}
		
		//insert
				System.out.println("------------------");
				ll.add(2, 100);
				
				for(Integer ele: ll)
				{
					System.out.println(ele);
				}
		
		
				//insert at beginning
				
				System.out.println("------------------");
				ll.addFirst(300);
				
				for(Integer ele: ll)
				{
					System.out.println(ele);
				}
		
				//delete
				
				System.out.println("------------------");
				ll.remove(3);
				
				for(Integer ele: ll)
				{
					System.out.println(ele);
				}
		
		
		
	}
	
	
}

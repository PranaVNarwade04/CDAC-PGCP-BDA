package com.cdac;

import java.util.Stack;

public class StackExmple
{

	public static void main(String[] args) 
	{
	
		Stack<Integer> s = new Stack<>();
		
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		
		System.out.println(s);
		
		System.out.println("----------");
		System.out.println(s.size());
		System.out.println("----------");
		System.out.println(s.pop());
		System.out.println("----------");
		System.out.println(s);
		System.out.println("----------");
		System.out.println(s.peek());
		System.out.println(s);
		System.out.println("----------");
		s.remove(2);
		System.out.println(s);
		
		
		
		
		
		
		
		
		
	} 
	
	
	
}

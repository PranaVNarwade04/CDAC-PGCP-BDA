package com.cdac;

public class MethodOverloadingExample 
{

	public static void search(int id)
	{
		System.out.println("found id");
	}
	
	public static void search(String name)
	{
		System.out.println("found name of product");
	}
	public static void main(String[] args) 
	{
	
		
		search("name");
		
	}
	
}

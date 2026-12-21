package com.cdac;

public class Exception2
{

	public static void main(String[] args) 
	{
	
		int[] num = {10,20,30,40};
		try
		{
		System.out.println(num[4]);
		
		}catch(Exception e)
		{
			System.out.println("A");
		}
		finally
		{
			System.out.println("closed the connection");
		}
		
		
		System.out.println("B");
		
	}
}

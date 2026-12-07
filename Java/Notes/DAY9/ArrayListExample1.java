package com.cdac;

import java.util.ArrayList;

public class ArrayListExample1 
{

	public static void main(String[] args) 
	{
	
//		int[] num = {10,20,30,40,50};
//		
//		for(int ele : num)
//		{
//			System.out.println(ele);
//		}
		
		ArrayList<Integer> al = new ArrayList<>();
		
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		
		for(Integer ele : al)
			{
				System.out.println(ele);
			}
		
		al.remove(2);
		System.out.println("-------------------");
		
		for(Integer ele : al)
		{
			System.out.println(ele);
		}
		
		
	}
	
}

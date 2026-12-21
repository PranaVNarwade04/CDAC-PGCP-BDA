package com.cdac;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIExample 
{

	public static void main(String[] args) 
	{
	
		List<Integer>numbers =Arrays.asList(10,15,20,30,40,35);
//		ArrayList<Integer> al = new ArrayList<>();
//		al.add(10);
//		al.add(15);
//		al.add(20);
//		
		
//		numbers.stream()
//		.forEach(n)->System.out.println(n);
		
//		for(Integer n :numbers)
//		{
//			System.out.println(n);
//		}
			
//		numbers.stream()
//		.filter(n-> n>30)
//		.forEach(n->System.out.println(n));
		
		//transform the each element into another value
		
//		numbers.stream()
//		.map(n-> n*n)
//		.forEach(n->System.out.println(n));
//		
		
		int sum =numbers.stream()
		.reduce(0, (a,b)->a+b);
		System.out.println(sum);
		
		
	List<Integer> res=	numbers.stream()
		.filter(n-> n%2==0)
		.collect(Collectors.toList());
	System.out.println(res);
	
	
		
		
	}
	
	
}

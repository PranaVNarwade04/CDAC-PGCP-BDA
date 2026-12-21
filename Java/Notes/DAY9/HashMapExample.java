package com.cdac;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample
{

	
	public static void main(String[] args) 
	{
	
		
		HashMap<Integer ,String> hm = new HashMap<>();
		
		hm.put(1, "bda sun beam");
		hm.put(2, "bda cdac pune");
		hm.put(3, "bda cdac blr");
		hm.put(4, "bda cdac hydr");
		
		
		for(Map.Entry<Integer, String> h :hm.entrySet())
		{
			System.out.println(h.getKey() + " "+ h.getValue());
		}
		
		
		System.out.println(hm.get(1));
		
		hm.put(3, "AI cdac blr");
		
		System.out.println("------------------");
		for(Map.Entry<Integer, String> h :hm.entrySet())
		{
			System.out.println(h.getKey() + " "+ h.getValue());
		}
		
		
		hm.remove(1);
		System.out.println("---------------");
		
		
		for(Map.Entry<Integer, String> h :hm.entrySet())
		{
			System.out.println(h.getKey() + " "+ h.getValue());
		}
		
	}
	
}

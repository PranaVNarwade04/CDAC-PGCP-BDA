package com.cdac;

public class HasARelationMain 
{

	public static void main(String[] args) 
	{
	
		Address add = new Address("Bangalore","karnataka",560043);
				
		Employee e = new Employee(1001,"shan",30000,add);
		e.displayEmployee();
		
	} 
	
	
	
}

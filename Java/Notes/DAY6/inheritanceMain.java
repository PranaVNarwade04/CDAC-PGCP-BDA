package com.cdac;

public class inheritanceMain 
{

	public static void main(String[] args) 
	{
	
		Developer d = new Developer(1001,"shan",30000,"nsm");
		d.DeveloperDetails();
		d.findDeveloperSal();
		
		System.out.println("---------------------------");
		
		Tester t = new Tester(1002,"raj",40000,"Selenium");
		t.displayTester();
		
		
		
	}
	
}

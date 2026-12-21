package com.cdac;

public class Tester extends Employee
{

	String tool;
	
	Tester(int empno,String name,float sal,String tool)
	{
		super(empno,name,sal);
		this.tool = tool;		
	}
	
	
	public void displayTester()
	{  displayEmployee();
		System.out.println(tool);
	}
	
	
	
}

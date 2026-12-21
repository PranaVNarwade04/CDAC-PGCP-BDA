package com.cdac;
abstract class Employee
{
	int empno;
	String name;
	float bsal;
	public Employee(int empno, String name, float bsal)
	{
		this.empno = empno;
		this.name = name;
		this.bsal = bsal;
	}
	
	abstract void calculateSal();
	
	void displayEmployee()
	{
		System.out.println(empno+name);
	}
}

class Manager extends Employee
{
	
	String designation;
	
	public Manager(int empno, String name, float bsal,String designation)
	{
		super(empno, name, bsal);
		this.designation = designation;
		
		
	}

	
	void calculateSal()
	{
		float netsal = bsal+3000+300-2000; 
		System.out.println(netsal);
	}
	
	
	void displayManger()
	{   super.displayEmployee();
		System.out.println(designation);
	}
	
	
	
	
	
	
}







public class AbstractionExampleMain 
{

	public static void main(String[] args) 
	{
	
		Manager m = new Manager(1001,"shan",30000,"admin");
		m.displayManger();
		m.calculateSal();
		
		
	}
	
}

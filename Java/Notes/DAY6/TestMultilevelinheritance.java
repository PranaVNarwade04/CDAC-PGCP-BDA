package com.cdac;

class Person
{
	String name;
	int age;
	public Person(String name, int age) 
	{
		
		this.name = name;
		this.age = age;
	}
	
	void displayPerson()
	{
		System.out.print(name+age);
	}
	
	
}

class Emp extends Person
{
	int empno;
     float sal;
	public Emp(String name, int age,int empno,float sal) 
	{
		super(name, age);
		this.empno = empno;
		this.sal = sal;
		
	}
	
	void displayEmpDetails()
	{
		displayPerson();
		System.out.print(empno +" " +sal);
	}
	
}

class Dev extends Emp
{
	String pname;
	
	public Dev(String name, int age, int empno, float sal,String pname) 
	{
		super(name, age, empno, sal);
		this.pname = pname;
		
	}

	void displayDeveloper()
	{
		displayEmpDetails();
		System.out.print(pname);
	}
	
	
	
}







public class TestMultilevelinheritance 
{

	public static void main(String[] args) 
	{
		
	Dev d = new Dev("raj",30,1001,40000,"acts");
	d.displayDeveloper();
	
	} 
	
	
}

package com.cdac;

public class Employee 
{
   int empno;
   String name;
   float sal;
   Address add;
   
public Employee(int empno, String name, float sal, Address add) {
	
	this.empno = empno;
	this.name = name;
	this.sal = sal;
	this.add = add;
}
   
	
void displayEmployee()
{
	
	System.out.println(empno+name+sal);
	add.displayAddress();
}


	
}

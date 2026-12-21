package com.cdac;

public class Employee 
{
     int empno;
     String name;
     float sal;
     
        
    Employee(int empno, String name, float sal) 
    {
		
		this.empno = empno;
		this.name = name;
		this.sal = sal;
	}


	public  void displayEmployee()
     {
    	System.out.println(empno+name+sal); 
     }
	
	
}

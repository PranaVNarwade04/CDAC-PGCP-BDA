package com.cdac;

public class Emp
{
	   int empno;
	   String name;
	   float basesal;
	   
	   public Emp(int empno, String name, float basesal) 
	   {
			
			this.empno = empno;
			this.name = name;
			this.basesal = basesal;
			
		}
	   
	    
	   
	  public void displayEmployee()
	   {
	   	
	   	System.out.println(empno+name+basesal);
	   
	   }
}

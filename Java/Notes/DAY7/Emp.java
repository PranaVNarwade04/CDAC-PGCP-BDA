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
	   
	  public void findBonus()
	   {
		   float bonus = basesal*0.05f;
		   System.out.println(bonus);
	   }
	   
	   
	  public void displayEmployee()
	   {
	   	
	   	System.out.println(empno+name+basesal);
	   
	   }
}

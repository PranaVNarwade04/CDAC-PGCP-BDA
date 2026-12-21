package com.cdac;

public class Developer extends Emp
{
	String pname;
	
	public Developer(int empno, String name, float basesal, String pname) 
	{
		super(empno, name, basesal);
		this.pname = pname;
	}

	public void findBonus()
	{
		super.findBonus();
		float bouns = basesal*0.10f;
		System.out.println(bouns);
	}
	
	void displayDeveloper()
	{  super.displayEmployee();
		System.out.println(pname);
	}
	
	
	
	
}

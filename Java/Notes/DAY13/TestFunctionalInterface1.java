package com.cdac;

interface Calculate 
{
public int add(int a,int b);
}
 

class TestFunctionalInterface1 
{

public static void main(String[] args) 
{
	Calculate c = (a,b)->a+b;
	
	System.out.println( c.add(10,20));
}

}
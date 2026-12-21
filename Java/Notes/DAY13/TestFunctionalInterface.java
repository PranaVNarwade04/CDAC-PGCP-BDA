package com.cdac;

interface greetings
{
  
  void sayHello(String name);
}



public class TestFunctionalInterface 
{

public static void main(String[] args) 
{
	greetings g = (name)->System.out.println("welcome  "+name);
	g.sayHello("nsnathan");
}

}

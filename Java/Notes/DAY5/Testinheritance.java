package com.cdac;
class A
{
  int i=10;
  
  void dispA()
  {
	  System.out.println(i);
  }
	
	
}
class B extends A
{
	int j =20;
	
	void dispB()
	  {
		  System.out.println(j);
	  }
	
}

class C extends B
{
	int h =30;
	
	void dispC()
	  {
		  System.out.println(h);
	  }
	
}

public class Testinheritance 
{

	public static void main(String[] args) 
	{
		
//		B b = new B();
//		b.dispB();
//		b.dispA();
//		
		C c = new C();
		c.dispA();
		c.dispB();
		c.dispC();
		
		
	}
	
	
}

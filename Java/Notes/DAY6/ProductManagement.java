package com.cdac;
import java.util.Scanner;

public class ProductManagement
{

	public Product[] createProductArray()
	{
		
      Product[] p = new Product[4];
		
		//create array of objects
		
		Scanner s = new Scanner(System.in);
		
		for(int i =0;i<3;i++)
		{	
			
			p[i] = new Product(s.nextInt(),s.next(),s.nextFloat());
			
	     }
		
		return p;
	}
	
	public void displayProducts(Product[] p)
	{
		for(int i =0;i<3;i++)
		{	
		
		p[i].displayProduct();
		
	     }
	}
	
	public void displayProductbyPrice(Product[] p)
	{
		System.out.println("-----------------");
		for(int i =0;i<3;i++)
		{	
		    if(p[i].price>30000)
		    p[i].displayProduct();
		
	     }
	}
	
	
}

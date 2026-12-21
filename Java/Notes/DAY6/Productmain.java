package com.cdac;

import java.util.Scanner;

public class Productmain 
{
	public static void main(String[] args) 
    {
		//create
		ProductManagement pm = new ProductManagement();
		Product[] p = pm.createProductArray();
		//display
		pm.displayProducts(p);
		//display the product price > 30000
		pm.displayProductbyPrice(p);
}
	}

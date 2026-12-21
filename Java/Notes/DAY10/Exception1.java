package com.cdac;

import java.util.Scanner;
public class Exception1 
{
	public static void calculate(int a, int b) 
	{
		
              try{
            	  int res = a/b;
                 System.out.println(res);
              }catch(ArithmeticException e)
              {
//            	 String msg = e.getMessage();
//            	 System.out.println(msg);
            	  
            	  System.out.println("b value should be greater than zero");
            	  
              }
              
	}
	public static void main(String[] args) 
	{
	    Scanner s = new Scanner(System.in);
	     int a = s.nextInt();
	     int b = s.nextInt();
	     
		 calculate(a,b);
		 
		 System.out.println("end of main");
	
	}

}

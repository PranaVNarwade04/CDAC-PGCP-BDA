package com.cdac;

public class Exception3
{
	
	public  static void checkbalance(int amount) 
	{
		try
		{
			if(amount<500)
		    throw new LessBalanceException("balance is less than 500");
		else
			System.out.println("withdraw is allowed"); 
		}
	
	catch(LessBalanceException e)
	{
		String msg = e.getMessage();
		System.out.println(msg);
	}
	
	}

	public static void main(String[] args) 
	{
	
		
		
		checkbalance(400);
		
		
		
	}

	 
	
	
}

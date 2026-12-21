package com.cdac;

public interface Payment 
{

	public void makePayment(int amount);
	
}

class UPI implements Payment
{
		
	public void makePayment(int amount)
	{
		System.out.println("payment of "+ amount +" processed using UPI");
	}
	
}


class NetBanking implements Payment
{
		
	public void makePayment(int amount)
	{
		System.out.println("payment of "+ amount +" processed using NetBanking");
	}
	
}


class DebitCard implements Payment
{
		
	public void makePayment(int amount)
	{
		System.out.println("payment of "+ amount +" processed using DebitCard");
	}
	
}
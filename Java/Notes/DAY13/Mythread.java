package com.cdac;

public class Mythread extends Thread
{

	
	@Override
	public void run()
	{
		for(int i=0;i<25;i++)
		{
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		   System.out.println(Thread.currentThread().getName()+" " +i);
		}

	}
	
	
	
	
	
	
	public static void main(String[] args) 
	{
	
		Mythread t1 = new Mythread();
		Mythread t2 = new Mythread();
		t1.start();
		t2.start();
		System.out.println("main ended");
		
	}
	
	
}

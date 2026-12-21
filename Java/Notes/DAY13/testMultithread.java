package com.cdac;

 class Mythread1 extends Thread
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


}

class Mythread2 extends Thread
{
	
	@Override
	public void run()
	{
		for(int i='a';i<'z';i++)
		{
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		   System.out.println(Thread.currentThread().getName()+" " +(char)i);
		}

	}
	
	
}

public class testMultithread
{
	public static void main(String[] args) 
	{
		Mythread1 t1 = new Mythread1();
		Mythread2 t2 = new Mythread2();
		
		t1.start();
		t2.start();
		System.out.println("main ended");
		
		
	}
}
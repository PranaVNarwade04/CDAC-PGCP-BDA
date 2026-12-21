package com.cdac;




public class TestThreadLambda 
{
     public static void displayNumbers()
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

	
     public static void displayAlphabet()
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
     
	public static void main(String[] args) 
	{
	
		Runnable r1 =()->displayNumbers();
		Runnable r2 =()->displayAlphabet();
		
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r2);
		
		t1.start();
		t2.start();
		
	}
	
}

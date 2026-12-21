package cdac;

import java.util.Scanner;

public class A3Exercise4 {
	public static int searchIndex(int[] arr,int num)
	{
		int len=arr.length;
		for (int i=0;i<len;i++)
		{
			if(arr[i]==num)
			{
				return i;
			}
		}
		System.out.println("No Element "+num+" Found in Array");
		return(-1);
	}
	
	public static void main(String[] args) {
	
		
     	 Scanner n = new Scanner(System.in);
	        

	        System.out.println("Enter the Size of Array: ");
	        int size = n.nextInt();
	        int[] arr = new int[size];
	        
	        
	        for(int i = 0; i < size; i++) {    
	            System.out.println("Enter the " + (i+1) + "th Element of Array:");
	            arr[i] = n.nextInt();
	        }
	       
	        
	    
	        System.out.println("Enter the number you want to search for:");
	        int num = n.nextInt();
	        
	        int index = searchIndex(arr, num);

	        
	        
	        if (index != -1) {
	            System.out.println("Number " + num + " is found at index " + index);
	        } else {
	            System.out.println("No Element " + num + " Found in Array");
	        }
	        
	        n.close();
	    }	
	}			

       
package cdac;

import java.util.Scanner;

public class A3Question2 {
	
	public static int maxElement(int[] Arr)
	{
		int max_ele=Arr[0];
		for (int n:Arr)
		{
			if(n>max_ele)
			{
				max_ele = n ;
			}
		}
		return max_ele;
	}
	
	public static int minElement(int[] Arr)
	{
		int min_ele=Arr[0];
		for (int n:Arr)
		{
			if(n<min_ele)
			{
				min_ele = n ;
			}
		}
		return min_ele;
	}
	
	
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Size of Array:");
		int size = s.nextInt();
		int Arr[]= new int[size];
		
		for (int i=0;i<size;i++)
		{
			System.out.println("Enter the"+(i+1)+"th element of Array:");
			int ele = s.nextInt();
			Arr[i] = ele ;
			
		}
		
		int max_ele=maxElement(Arr);
		int min_ele=minElement(Arr);
		System.out.println("Max Element of Array is:"+ max_ele);
		System.out.println("Min Element of Array is:"+ min_ele);
		s.close();
		
}
}
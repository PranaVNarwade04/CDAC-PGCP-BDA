package cdac;

import java.util.Scanner;

public class A3Question3 {

	public static int[] create_Array()
	{
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Size of Array: ");
		int size = s.nextInt();

		int Arr[]=new int [size];
		
		for(int i=0;i<size;i++)
		{	
			System.out.println("Enter the"+(i+1)+"th Element of Array:");
			int ele=s.nextInt();
			Arr[i]=ele;
		}
		s.close();
		return Arr;
	}
	
	
	public static void main(String[] args) 
	{
		
		int Arr[]=create_Array();
		
		int count_even=0;
		int count_odd=0;
		
		for (int n:Arr)
		{
			if(n%2==0)
			{
				count_even=count_even+1;
			}
			else
			{
				count_odd=count_odd+1;
			}
		}
		
		System.out.println("Count of Even Numbers: "+ count_even);
		System.out.println("Count of Odd Numbers: "+ count_odd);

	}

}

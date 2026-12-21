package cdac;

import java.util.Scanner;

public class A3Question1 {
	public static void main(String[] args)
	{
		System.out.println("Enter the Size of Array: ");
		Scanner g = new Scanner(System.in);
		int size = g.nextInt();
		int Arr[] = new int[size];
		
		
		for(int i=0;i<size;i++)
		{
			System.out.println("Enter the"+(i+1)+"th Element of Array:");
			int ele = g.nextInt();
			Arr[i] = ele;
			
		}
		
		int summ = 0;
		for (int n:Arr)
		{
			summ= summ + n ;
			
		}
		
		System.out.println("Sum of Array="+ summ);
		int average= summ / size ;
		System.out.println("Average of Array="+ average);
		
		g.close();

}
}
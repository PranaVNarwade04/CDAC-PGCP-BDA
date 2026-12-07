package cdac;

import java.util.Scanner;

public class A3Exercise6 {
	
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        System.out.println("Enter the number of elements (n): ");
        int n = s.nextInt();
        
        int[] arr = new int[n];
        
        System.out.println("Enter the " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt();
        }
        
        System.out.println("Duplicate elements:");
        
        for (int i = 0; i < n; i++) {
      
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                    break; 
                }
            }
        }   
        s.close();
    } }
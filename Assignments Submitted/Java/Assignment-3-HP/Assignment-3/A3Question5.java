package cdac;

import java.util.Scanner;

public class A3Question5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        System.out.print("Enter the number of elements (n): ");
        int n = s.nextInt();
        
        int[] arr = new int[n];
        
  
        System.out.println("Enter the " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt();
        }
        
        System.out.println("Output:");

        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(); 
        
        s.close();
    }
}
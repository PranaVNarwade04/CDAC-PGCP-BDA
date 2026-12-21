package cdac; 
import java.util.Scanner;

public class A3Exercise7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements (n): ");
        int n = scanner.nextInt();

        int[] numbers = new int[n];

        
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        StringBuilder positiveNumbers = new StringBuilder();
        StringBuilder negativeNumbers = new StringBuilder();
        int zeroCount = 0;
        for (int i = 0; i < n; i++) {
            if (numbers[i] > 0) {
                positiveNumbers.append(numbers[i]).append(" ");
            } else if (numbers[i] < 0) {
                negativeNumbers.append(numbers[i]).append(" ");
            } else {
                zeroCount++;
            }
        }

        System.out.println("\nOutput:");
        System.out.println("Positive numbers: " + positiveNumbers.toString().trim());
        System.out.println("Negative numbers: " + negativeNumbers.toString().trim());
        System.out.println("Zero values: " + zeroCount);

        scanner.close();
    }
}
import java.util.Scanner;
public class BusTicketFare {
    static int calculateFare(int age) {
        if (age < 5) {
            return 0;
        } else if (age <= 12) {
            return 20;
        } else if (age <= 59) {
            return 40;
        } else {
            return 25;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();
        System.out.print("Enter passenger age: ");
        int age = sc.nextInt();
        if (age < 0) {
            System.out.println("Invalid age!");
        } else {
            int fare = calculateFare(age);
            System.out.println("\n--- Bus Ticket Details ---");
            System.out.println("Passenger Name: " + name);
            System.out.println("Passenger Age: " + age);
            System.out.println("Ticket Fare:" + fare);
        }
        sc.close();
    }
}

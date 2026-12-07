import java.util.Scanner;
public class MobileDataUsage {
    static int calculateCharge(double dataUsage) {
        if (dataUsage <= 1) {
            return 50;
        } else if (dataUsage <= 5) {
            return 100;
        } else if (dataUsage <= 10) {
            return 200;
        } else {
            return 350;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter mobile number: ");
        long mobileNumber = sc.nextLong();
        System.out.print("Enter data usage in GB: ");
        double dataUsage = sc.nextDouble();
        int charge = calculateCharge(dataUsage);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Data Usage: " + dataUsage + " GB");
        System.out.println("Final Charge:" + charge);
        sc.close();
    }
}

public class A3Question8 {
    public static void main(String[] args) {

        // Expect 4 arguments: name + 3 marks
        if (args.length != 4) {
            System.out.println("Usage: java StudentResult <Name> <Mark1> <Mark2> <Mark3>");
            return;
        }

        String name = args[0];
        int m1 = Integer.parseInt(args[1]);
        int m2 = Integer.parseInt(args[2]);
        int m3 = Integer.parseInt(args[3]);

        int total = m1 + m2 + m3;
        double average = total / 3.0;

        String result = (m1 >= 40 && m2 >= 40 && m3 >= 40) ? "PASS" : "FAIL";

        System.out.println("Student Name: " + name);
        System.out.println("Mark 1: " + m1);
        System.out.println("Mark 2: " + m2);
        System.out.println("Mark 3: " + m3);
        System.out.println("Total: " + total);
        System.out.println("Average: " + String.format("%.2f", average));
        System.out.println("Result: " + result);
    }
}
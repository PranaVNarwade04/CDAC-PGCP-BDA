import java.util.Scanner;
public class StudentGrade {
    static char calculateGrade(int marks) {
        if (marks >= 90 && marks <= 100) {
            return 'A';
        } else if (marks >= 75) {
            return 'B';
        } else if (marks >= 60) {
            return 'C';
        } else if (marks >= 50) {
            return 'D';
        } else {
            return 'F';
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student marks: ");
        int marks = sc.nextInt();
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Enter marks between 0 and 100.");
        } else {
            char grade = calculateGrade(marks);
            System.out.println("Student Grade: " + grade);
        }
        sc.close();
    }
}

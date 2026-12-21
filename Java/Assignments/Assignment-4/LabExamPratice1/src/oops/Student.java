package oops;

public class Student
{
	int studentId;
	String studentName;
	double baseTuitionFee;
	
	public Student(int studentId, String studentName, double baseTuitionFee)
	{
		this.studentId = studentId;
		this.studentName = studentName;
		this.baseTuitionFee = baseTuitionFee;
	}
	
//-------------------------------------------------------------------------------------------------------------------------
	
	public static void line()
	{
		System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------");
	}

//-------------------------------------------------------------------------------------------------------------------------	
	
	public void displayDetails()
	{
		System.out.println("------------------------------------------------University Student Details-------------------------------------------------");
		System.out.println("Student ID          :        "+studentId);
		System.out.println("Student Name        :        "+studentName);
		System.out.println("Base Tution Fee     :        "+baseTuitionFee);
		System.out.println("Total Fee           :        "+calculateTotalFee());
		line();
	}

//-------------------------------------------------------------------------------------------------------------------------	
	
	public double calculateTotalFee()
	{
		return(baseTuitionFee+1000);
	}
}
//-------------------------------------------------------------------------------------------------------------------------

//Problem: University Student Fee Management
//Type: Hierarchical Inheritance & Method Overriding
//Time Limit: 1 Hour
//
//Common Instructions: Create a base class and two derived classes. Define appropriate instance variables. Use parameterized constructors with super() to initialize data. Create a method in the base class, and override it in both derived classes to demonstrate polymorphic behavior. Display the results using a separate main class without using a Scanner.
//
//1. Create a Base Class: Student
//
//Attributes: studentId (int), studentName (String), baseTuitionFee (double).
//
//Constructor: A parameterized constructor to initialize all three details.
//
//Method 1: displayStudentDetails() to print the ID, Name, and Base Fee.
//
//Method 2 (The Target for Overriding): calculateTotalFee()
//
//Base Logic: A standard university student just pays the base tuition plus a flat ₹1,000 library fee. Print and return this total amount.
//
//4. Main Execution Class: UniversityMain
//
//Hardcode the object creation (No Scanner).
//
//Create a standard Student object. Call displayStudentDetails() and calculateTotalFee().
//
//Create an EngineeringStudent object. Call displayStudentDetails() and calculateTotalFee().
//
//Create a PharmacyStudent object (give them more than 100 duty hours so the discount triggers). Call displayStudentDetails() and calculateTotalFee().
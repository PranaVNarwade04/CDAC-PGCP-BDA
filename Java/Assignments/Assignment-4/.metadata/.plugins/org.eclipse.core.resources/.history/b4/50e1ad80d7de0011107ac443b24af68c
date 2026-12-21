package eLearningCourseManagement;

public abstract class Course
{
	int courseId;
	String courseName;
	double baseFee;
	
	static int totalCourses=0;

	public Course(int courseId, String courseName, double baseFee)
	{
		this.courseId = courseId;
		this.courseName = courseName;
		this.baseFee = baseFee;
	}

//----------------------------------------------------------------------------------------------------	
	
	public static void line()
	{
		System.out.println("-----------------------------------------------------------------------------------------------------------");
	}
	
//----------------------------------------------------------------------------------------------------
	
	public void displayCourseDetails()
	{
		System.out.println("======================================================Course Details======================================================");
		System.out.println("Course Id                 : "+courseId);
		System.out.println("Course Name               : "+courseName);
		System.out.println("Base Fee                  : "+baseFee);
		Course.line();
	}
	public abstract double calculateTotalFee();
}

//----------------------------------------------------------------------------------------------------

/* Question 1: OOPs – E-Learning Course Management (20 Marks)
Topic: Abstract Classes, Interfaces, Inheritance, Static Variables (No Scanner Needed)

1. Create an Abstract Class: Course (4 Marks)

Instance Variables: courseId (int), courseName (String), baseFee (double).

Static Variable: totalCourses (to track total objects created).

Methods:

Parameterized constructor to initialize the 3 variables and increment the static counter.

Concrete method displayCourseDetails() to print the ID, Name, and Base Fee.

Abstract method calculateTotalFee() returning a double.

4. Create Derived Class: DataScienceCourse (4 Marks)

Inherits Course and Implements CertificateEligible.

Additional Variable: cloudComputeFee (double).

Constructor: Parameterized constructor using super().

Overridden Methods:

calculateTotalFee(): Returns baseFee + cloudComputeFee plus an additional 18% tax on that sum.

issueCertificate(): Returns the string: "Advanced Certificate awarded for Data Science."

5. Main Class & Execution (5 Marks)

Hardcode 2 ProgrammingCourse and 2 DataScienceCourse objects.

For each course, call the display method, print the Final Total Fee, and print the Certificate status.

Finally, display the static totalCourses count */

package studentFileHandling;
import java.io.Serializable;

public class Student implements Serializable
{
	int sid;
	String sName;
	double marks;
	
	public Student(int sid, String sName, double marks)
	{
		this.sid = sid;
		this.sName = sName;
		this.marks = marks;
	}

//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	
	
	public static void line()
	{
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	

	public void displayDetails()
	{
		System.out.println("================================================================STUDENT's DETAILS===============================================================================================================");
		System.out.println("Student ID             :         "+sid);
		System.out.println("Student Name           :         "+sName);
		System.out.println("Student Marks          :         "+marks);
		line();
	}
	
}

//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------	

/*
 * PRACTICE PROBLEM 2: Object-Based File Read and Write (Strictly NO ArrayList)
 * Based directly on Assignment 4, Program 3.
 * 
 * Problem Statement:
 * Create a Student class with the following properties:
 * - sid (int) - Student ID
 * - name (String) - Student Name
 * - mark (double) - Student Mark
 * 
 * Write a Java program to create five Student objects and store them sequentially 
 * in a file named student.dat using ObjectOutputStream.
 * Read the stored objects using ObjectInputStream and display the student details.
 * 
 * Requirements:
 * 1. Create a Student class implementing Serializable[cite: 27].
 * 2. Create a parameterized constructor and a displayDetails() method.
 * 3. In main(), create five individual Student objects[cite: 27].
 * 4. Write all five objects sequentially into student.dat using a loop or 
 *    five separate writeObject() calls[cite: 27]. (Do NOT use arrays or Collections).
 * 5. Read the objects from the file one by one using ObjectInputStream[cite: 27].
 * 6. To know when to stop reading, you MUST use an infinite loop: while(true) 
 *    and catch the EOFException (End Of File) to break out of the loop.
 * 7. Display Student ID, Name, and Mark as you read each object[cite: 27].
 */
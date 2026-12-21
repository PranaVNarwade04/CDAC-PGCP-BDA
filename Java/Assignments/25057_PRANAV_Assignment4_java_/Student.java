package cdac;

import java.util.Scanner;

public class Student
{
	
	int stud_id;
	String name;
	int marks;
	
	 
	void read()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Id: ");
		stud_id= sc.nextInt();
		
		System.out.println("Enter Student Name: ");
		name=sc.next();
		
		System.out.println("Enter Student Makrs: ");
		marks=sc.nextInt();
	}
	
	
	void line()
	{
		System.out.println("----------------------------------------------------------------------------------------------");
	}
	
	void display()
	{
		line();
		System.out.println("Student Id: "+ stud_id);
		System.out.println("Student Name: "+name);
		System.out.println("Student Marks: "+marks);
		line();
		
	}
	
	String findResult()
	{
		if(marks>50)
		{
			return("Pass");
		}
		else
		{
			return("Fail");
		}
	}
	

	
public static void main(String[] args)
	{
		Student stud_1=new Student();
		
		// Manual Data Ingestion, Can use method instead
		stud_1.stud_id=1001;
		stud_1.name="Pranav";
		stud_1.marks=89;
		
		stud_1.display();
		System.out.println("Result: "+stud_1.findResult());
		stud_1.line();
		
		Student stud_2= new Student();
		stud_2.read();
		stud_2.display();
		System.out.println("Result: "+stud_2.findResult());
		stud_2.line();
		
		Student stud_3= new Student();
		stud_3.read();
		stud_3.display();
		System.out.println("Result: "+stud_3.findResult());
		stud_3.line();
		
		
	
	}
}
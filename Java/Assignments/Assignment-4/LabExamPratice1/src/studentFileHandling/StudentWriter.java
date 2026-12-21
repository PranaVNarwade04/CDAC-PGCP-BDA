package studentFileHandling;

import java.io.*;

public class StudentWriter
{
	public static void main(String[] args)
	{
		try
		{
		FileOutputStream fos = new FileOutputStream("student.dat");
		ObjectOutputStream oos= new ObjectOutputStream(fos);
		
		Student s1= new Student(101,"Pranav",40);
		Student s2= new Student(102,"Rajiv",60);
		Student s3= new Student(103,"Hemant",90);
		
		oos.writeObject(s1);
		oos.writeObject(s2);
		oos.writeObject(s3);
		
		System.out.println("Students SUCCESSFULLY written in File Named: students.dat !");
		oos.close();
		Student.line();
		}
		catch(IOException e)
		{
			System.out.println("File Not FOUND!");
			Student.line();
		}

	}
}

//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
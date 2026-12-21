package studentObjects;
import java.io.*;
import java.io.Serializable;

public class Studentwriter implements Serializable
{
	public static void main(String[] args) throws IOException 
	{
		FileOutputStream fos = new FileOutputStream("student.dat"); 
		ObjectOutputStream oos = new ObjectOutputStream(fos); 

		Student s1=new Student(01,"pranav",100);
		
		Student s2=new Student(02,"arnav",70);
		Student s3=new Student(03,"Mahan",80);
		Student s4=new Student(04,"Vinod",90);
		Student s5=new Student(05,"Praveen",10);
		
		oos.writeObject(s1);
		oos.writeObject(s2);
		oos.writeObject(s3);
		oos.writeObject(s4);
		oos.writeObject(s5);
		
		
		System.out.println("input done");
		
		fos.close();
		oos.close();
	}
}

package studentFileHandling;
import java.io.*;

public class StudentReader
{
	public static void main(String[] args) throws ClassNotFoundException
	{
		try
		{
			FileInputStream fos = new FileInputStream("student.dat");
			ObjectInputStream ois= new ObjectInputStream(fos);
			
			try {
				Student obj;
					while((obj=(Student) ois.readObject())!=null)
					{
						obj.displayDetails();
					}
				}
			catch(EOFException e)
				{
					System.out.println("Students SUCCESSFULLY Read From File Named: students.dat !");
					ois.close();
				}
				Student.line();
			}
			
		catch(IOException e)
		{
			System.out.println("File: student.dat Not FOUND!");
			Student.line();
		}
	}
}

//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
package studentObjects;
import java.io.*;
import java.io.Serializable;

public class studentReader implements Serializable 
{
	public static void main(String[] args) throws IOException, ClassNotFoundException 
	{
		FileInputStream fis =new FileInputStream("student.dat");
		ObjectInputStream ois = new ObjectInputStream(fis);
		
//		Student st = (Student) ois.readObject();
//		st.display();
		Student std;
		
	try 
	{
		while ((std=(Student)ois.readObject())!=null)
		{
			std.display();
		}
	}
	
	catch(EOFException e)
	{
		System.out.println("done");
	}
		
		ois.close();
		fis.close();
	}
}

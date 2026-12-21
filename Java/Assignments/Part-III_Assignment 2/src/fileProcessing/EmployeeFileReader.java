package fileProcessing;

import java.io.IOException;
import java.io.FileReader;
import java.util.*;

public class EmployeeFileReader
{
	public void readEmployeeDetails() throws IOException
	{
		FileReader fr = new FileReader("employee.txt");
		Scanner s = new Scanner(fr);
		
		int ch;
		
		while ((ch = fr.read()) != -1)
		{
			ch = (char) ch;
			System.out.println(ch);	
		}
		
		s.close();
		fr.close();
	}
}

//-------------------------------------------------------------------------------------------------------------------------------------------------------

//Develop a Java application to read employee details from a text file.
//•	Create a class EmployeeFileReader with a method readEmployeeDetails() that reads employee details from a file named employee.txt.
//•	Use the throws IOException declaration in the method signature to indicate that the method may generate an input/output exception.
//•	Read and display the employee details from the file.
//•	Handle the exception in the calling method using a try-catch block.
//•	Display an appropriate error message if the file is unavailable or cannot be read.

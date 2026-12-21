package fileProcessing;

import java.io.IOException;

public class FileMain
{
	public static void main(String[] args)
	{
		EmployeeFileReader e = new EmployeeFileReader();
		
		try
		{
			e.readEmployeeDetails();
		}
		catch(IOException io)
		{
			System.out.println("File can not be read or Not Found!");
		}
	}

	
}

//-------------------------------------------------------------------------------------------------------------------------------------------------------

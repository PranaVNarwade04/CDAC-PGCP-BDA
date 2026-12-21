package bookObjectWR;

import java.io.IOException;

public class BookMain
{
	public static void main(String[] args)
	{
		try
		{
			FileWriter fw = new FileWriter();
			FileReader fr = new FileReader();
			
			Book.line();
			System.out.println("Writing data TO DISK");
			fw.BookWriter();
			
			Book.line();
			System.out.println("Reading data FROM DISK");
			fr.BookReader();
		}
		catch(IOException io)
		{
			System.out.println("--------------------------------------------------------------------Input Exception Occured-------------------------------------------------------------------------------------------------------");
		}
		catch(ClassNotFoundException c)
		{
			System.out.println("--------------------------------------------------------------------Class Not Exception Occured---------------------------------------------------------------------------------------------");
		}

	}
}

//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
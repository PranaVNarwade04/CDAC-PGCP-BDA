package com.cdac;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWrite 
{

	public static void main(String[] args) throws IOException 
	{
	
		Scanner s = new Scanner(System.in);
		//read string from console
		
//		String msg1 = s.nextLine();
//		String msg2 = s.nextLine();
		String msg;
		
		FileWriter fw = new FileWriter("bda.txt",true);
		
		while(!(msg = s.nextLine()).equals("bye"))
		{
			fw.write(msg+"\n");
		}
		
		
		//write string to the file(bda.txt)
		
		
		
		
		
		System.out.println("file write operation is over");
		fw.close();
		
		
		
	}
	
	
}

package com.cdac;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Exception4 
{

	public static void createFile() 
	{
		try {
			FileReader fr = new FileReader("dbda.txt");
		} catch (FileNotFoundException e) {
			
			//e.printStackTrace();
			System.out.println("file not created"); 
		
		}
		
		
	}
	
	
	
	public static void main(String[] args) 
	{
	
		
		createFile();
		
		System.out.println("last line");
		
		
		
	}

	
}

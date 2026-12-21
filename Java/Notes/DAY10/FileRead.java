package com.cdac;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class FileRead 
{

	public static void main(String[] args) throws IOException 
	{
	
		FileReader fr = new FileReader("bda.txt");
		BufferedReader br = new BufferedReader(fr);
		
		
//		int ch;
//		
//		while((ch=fr.read())!=-1)
//		{
//			
//			System.out.print((char)ch); 
//			
//		}
		
		String msg;
		
		while((msg=br.readLine())!=null)
		{
			System.out.println(msg);
		}
		
		
		
//		String msg1=br.readLine();
//		String msg2=br.readLine();
//		String msg3=br.readLine();
//		String msg4=br.readLine();
//		
//		
//		
//		System.out.println(msg2);
//		System.out.println(msg3);
//		System.out.println(msg4);
		
		
		fr.close();
		br.close();
		
		         
		
		
	}
	
}

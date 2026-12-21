package com.cdac;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class EmployeeWrite 
{

	public static void main(String[] args) throws IOException 
	{
	
		Employee e1 = new Employee(1001,"nsnathan",40000);
		Employee e2 = new Employee(1002,"Tanishq",100000);
		Employee e3 = new Employee(1003,"Akash",1000000);
		
		
		FileOutputStream fos = new FileOutputStream("stu.dat");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        
        oos.writeObject(e1);
        oos.writeObject(e2);
        oos.writeObject(e3);
        
        System.out.println("object write is over");
        fos.close();
        oos.close();
        
        
        
        
        
        
        
        
        
        
        
		
		


		
		
		
		
	}
	
}

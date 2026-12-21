package com.cdac;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class EmployeeRead{
	
public static void main(String[] args) throws IOException, ClassNotFoundException 
{

	FileInputStream fis = new FileInputStream("stu.dat");
    ObjectInputStream ois = new ObjectInputStream(fis);
    
//             Employee e1=(Employee) ois.readObject();
//             Employee e2=(Employee) ois.readObject();
//             Employee e3=(Employee) ois.readObject();
//             e1.displayEmployee();
//             e2.displayEmployee();
//             e3.displayEmployee();
    
             Employee obj;
             
            ArrayList<Employee> al = new ArrayList<>();
            
             
            try
            {
            	while((obj = (Employee) ois.readObject())!=null)
            
            {
            	//obj.displayEmployee();
            	
            	al.add(obj);
            	
            }
            }catch(EOFException e)
            {
            	//System.out.println("end of file");
            }
             
             
            for(Employee e      :al)
            {
            	e.displayEmployee();
            }
            
             fis.close();
             ois.close();
    
    
	
}
}

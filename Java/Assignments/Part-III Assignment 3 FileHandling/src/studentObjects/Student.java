package studentObjects;

import java.io.Serializable;

public class Student implements Serializable 
{
	int sid;
	String name;
	double mark;
	
	Student(int sid,String name,double mark) 
	{
		this.sid=sid;
		this.name=name;
		this.mark=mark;
	}
	void display()
	{
		System.out.println(sid + " "+ name + " "+ mark);
	}
}

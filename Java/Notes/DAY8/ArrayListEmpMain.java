package com.cdac;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListEmpMain 
{

	public static void main(String[] args) 
	{
	
		Emp e1 = new Emp(1001,"shan",40000);
		Emp e2 = new Emp(1002,"raj",50000);
		Emp e3 = new Emp(1003,"ravi",60000);
		//create
		
		ArrayList<Emp>  al = new ArrayList<>();
		
		al.add(e1);
		al.add(e2);
		al.add(e3);
		
		//iterate
		
		for(Emp e:al)
		{
			e.displayEmployee();
		}
		
		
		//update
		System.out.println("enter empno,sal to update");
		Scanner s = new Scanner(System.in);
		int no = s.nextInt();
		float sa = s.nextFloat();
		
		for(Emp e:al)
		{
			
			if(e.empno == no)
			{
				e.basesal = sa;
			}
			
			
		}
		
		//after update
		System.out.println("----------------");
		
		for(Emp e:al)
		{
			e.displayEmployee();
		}
		
		//delete
		System.out.println("enter empno to delete");
		no = s.nextInt();
		int pos =0;
		for(Emp e:al)
		{
			if(e.empno == no)
			{
				pos =al.indexOf(e);
				
			}
		}
		al.remove(pos);
		
		
		System.out.println("-----------------");
		
		for(Emp e:al)
		{
			e.displayEmployee();
		}
		
	}
	
}

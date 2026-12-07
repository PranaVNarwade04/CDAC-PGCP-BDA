package cdac;

import java.util.Scanner;

public class Employee
{
	int ID;
	String name;
	int salary;
	
	public static void line()
	{
		System.out.println("----------------------------------------------------------------------------------------------------------");
	}
	
	void read()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter ID of Employee: ");
		ID = sc.nextInt();
		
		System.out.println("Enter name of Employee: ");
		name = sc.next();
		
		System.out.println("Enter basic salary of Employee: ");
		salary = sc.nextInt();
		
		line();
	}
	
	void display()
	{
		System.out.println("Employee ID: "+ ID);
		System.out.println("Employee Name: "+name);
		System.out.println("Employee salary "+salary);
		
		// Salary is calculated and returned here
		System.out.println("Updated Salary: "+calculateSalary());
		line();
		
	}
	
	double calculateSalary()
	{
		double hra= salary*0.20;
		double da=salary*0.10;
		
		System.out.println("HRA: "+hra);
		System.out.println("DA: "+da);
		double cal_salary= salary+hra+da;
		return cal_salary;
	}
	
	public static void main(String[] args)
	{
		  Employee emp1 = new Employee();
		  emp1.read();
		  emp1.display();
		  
		  Employee emp2 = new Employee();
		  emp2.read();
		  emp2.display();
		  
		  
		  Employee emp3 = new Employee();
		  emp3.read();
		  emp3.display();
		  
	}
	
}

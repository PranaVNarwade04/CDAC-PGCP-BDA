package employeeLeaveManagement;

import java.util.Scanner;

public class EmploeeMain
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the Employee ID: ");
		int id = s.nextInt();
		
		System.out.println("Enter the Name of Employee: ");
		String name = s.next();
		
		System.out.println("Enter the Number of Leaves Allocated to the Employee: ");
		int leave = s.nextInt();
		
		Employee e1 = new Employee(id,name,leave);
		Employee e2 = new Employee(1002,"Pranav",25);
		
		e1.displayDetails();
		e2.displayDetails();
		
		try
		{
			e1.applyLeave(15);
			e2.applyLeave(10);
		}
		catch(InsufficientLeaveException il)
		{
			System.out.println(il);
		}
		s.close();
	}
}

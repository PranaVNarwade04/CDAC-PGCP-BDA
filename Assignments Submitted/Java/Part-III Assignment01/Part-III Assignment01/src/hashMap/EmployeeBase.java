package hashMap;

public class EmployeeBase
{
	int empId;
	String eName;
	String eDept;
	double eSal;
		
	EmployeeBase(int empId,String eName, String eDept, double eSal)
	{
		this.empId=empId;
		this.eName=eName;
		this.eDept=eDept;
		this.eSal=eSal;	
	}
//------------------------------------------------------------------------------------------------
	void displayDetails() 
	{
		EmployeeMethod.line();
		System.out.println("Employee ID: "+empId);
		System.out.println("Employee Name: "+ eName);
		System.out.println("Employee Department: "+eDept);
		System.out.println("Employee Salary: "+eSal);	
		EmployeeMethod.line();
	}
//------------------------------------------------------------------------------------------------
}


//Problem 5: Map with Objects – Employee Record Management
//An organization maintains employee records and needs to retrieve employee details quickly using each employee's unique employee ID.
//Develop a Java program using a Map<Integer, Employee> to manage employee records, where the employee ID is the key and the Employee object is the value.
//Requirements:
//•	Create an Employee class with employee ID, employee name, department, and salary as data members.
//•	Define a parameterized constructor to initialize employee details.
//•	Add multiple employee objects to a HashMap using employee ID as the key.
//•	Display all employee records using entrySet().
//•	Search for an employee using employee ID.
//•	Update an employee's salary using employee ID.
//•	Delete an employee record using employee ID.
//•	Check whether a particular employee ID exists in the map.
//•	Display the total number of employee records.
//•	Display an appropriate message when the employee ID is not found.
package oops;

public class UniversityMain
{
	public static void main(String[] args)
	{
		
	Student 			s = new Student(1001,"Raj",12000);
	
	EngineeringStudent es1 = new EngineeringStudent(1002,"Pranav",20000,"AI",5000);
	EngineeringStudent es2 = new EngineeringStudent(1003,"Pratik",30000,"BDA",7500);
	PharmacyStudent    ps1 = new PharmacyStudent(1004,"Projyant",45000,105,10000);
	PharmacyStudent    ps2 = new PharmacyStudent(1005,"Vijay",30000,95,2000);
	
	s.displayDetails();
	es1.displayDetails();
	es2.displayDetails();
	ps1.displayDetails();
	ps2.displayDetails();
	}
}

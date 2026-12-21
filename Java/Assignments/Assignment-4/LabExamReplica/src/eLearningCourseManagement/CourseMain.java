package eLearningCourseManagement;

public class CourseMain
{
	public static void main(String[] args)
	{
		labPlatformFee l1 = new labPlatformFee(101,"Pranav",20000,5000);
		labPlatformFee l2 = new labPlatformFee(102,"Srushti",10000,2500);
		
		DataScienceCourse d1 = new DataScienceCourse(103,"Manish",12000,6000);
		DataScienceCourse d2 = new DataScienceCourse(104,"Abhishek",15000,500);
		
		l1.displayCourseDetails();
		l2.displayCourseDetails();
		d1.displayCourseDetails();
		d2.displayCourseDetails();
	}
}

//--------------------------------------------------------------------------------------------------------
package eLearningCourseManagement;

public class DataScienceCourse extends Course implements CertificateEligible
{
	double cloudComputeFee;

	public DataScienceCourse(int courseId, String courseName, double baseFee, double cloudComputeFee)
	{
		super(courseId, courseName, baseFee);
		this.cloudComputeFee = cloudComputeFee;
	}
//----------------------------------------------------------------------------------------------------	

	@Override
	public String issueCertificate()
	{
		return("Advanced Certificate awarded for Data Science.");
	}
//----------------------------------------------------------------------------------------------------	

	@Override
	public double calculateTotalFee()
	{
		return((baseFee + cloudComputeFee)*1.8);
	}
	
//----------------------------------------------------------------------------------------------------
	
	public void displayCourseDetails()
	{
		super.displayCourseDetails();
		System.out.println("======================================================DataScience Course Details======================================================");
		System.out.println("Cloud Compute Fee         : "+cloudComputeFee);
		System.out.println("Certificate               : "+issueCertificate());
		System.out.println("Calculate Total Fee       : "+calculateTotalFee());
		Course.line();
	}
}

//----------------------------------------------------------------------------------------------------	


/*
4. Create Derived Class: DataScienceCourse (4 Marks)

Inherits Course and Implements CertificateEligible.

Additional Variable: cloudComputeFee (double).

Constructor: Parameterized constructor using super().

Overridden Methods:

calculateTotalFee(): Returns baseFee + cloudComputeFee plus an additional 18% tax on that sum.

issueCertificate(): Returns the string: "Advanced Certificate awarded for Data Science."
*/

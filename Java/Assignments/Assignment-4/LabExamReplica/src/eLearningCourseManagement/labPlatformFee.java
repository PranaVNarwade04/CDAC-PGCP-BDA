package eLearningCourseManagement;

public class labPlatformFee extends Course implements CertificateEligible
{
	double labPlatformFee;
	
	public labPlatformFee(int courseId, String courseName, double baseFee, double labPlatformFee)
	{
		super(courseId, courseName, baseFee);
		this.labPlatformFee = labPlatformFee;
	}

//----------------------------------------------------------------------------------------------------	
	
	@Override
	public double calculateTotalFee()
	{
		return (baseFee+ labPlatformFee);
	}
	
//----------------------------------------------------------------------------------------------------	
	
	@Override
	public String issueCertificate()
	{
		return("Certificate of Completion awarded for Programming.");
	}

//----------------------------------------------------------------------------------------------------	
	
	public void displayCourseDetails()
	{
		super.displayCourseDetails();
		System.out.println("======================================================Lab Plaform Fee Course Details======================================================");
		System.out.println("Lab Platform Fee          : "+labPlatformFee);
		System.out.println("Certificate               : "+issueCertificate());
		System.out.println("Calculate Total Fee       : "+calculateTotalFee());
		Course.line();
	}	
}

//----------------------------------------------------------------------------------------------------

/* 3. Create Derived Class: ProgrammingCourse (4 Marks)

Inherits Course and Implements CertificateEligible.

Additional Variable: labPlatformFee (double).

Constructor: Parameterized constructor using super().

Overridden Methods:

calculateTotalFee(): Returns baseFee + labPlatformFee.

issueCertificate(): Returns the string: "Certificate of Completion awarded for Programming."
*/

//----------------------------------------------------------------------------------------------------
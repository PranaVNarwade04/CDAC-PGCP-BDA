import java.util.Scanner;

public class CreatingArray {
	
 // "----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"
    
    // Creating Array
    public static Patient[] createArray(String hospitalName,int patientCount)
    {
        Scanner s = new Scanner(System.in);
       
        Patient[] arr= new Patient[patientCount];
        
        for(int i=0;i<patientCount;i++)
        {
        	System.out.println("\nEnter the Patient ID: ");
        	int Pid=s.nextInt();
        	
        	System.out.println("\nEnter the Patient Name");
        	String Pname=s.next();
        	
        	System.out.println("\nEnter the Number of days Patient was admitted: ");
        	int Pdays=s.nextInt();
        	
        	System.out.println("\nEnter charge per day: ");
        	int Pcharges=s.nextInt();
        	
        	// Calculating ROomBill
        	int PBill = Pcharges*Pdays;
        	
        	
        	// Adding objects to Array      	
        	arr[i]=new Patient(Pid,Pname,Pdays,Pcharges,PBill);
  
        	Patient.line();
        }
        
   	 s.close();
   	 return arr;
        
    	
    }


}

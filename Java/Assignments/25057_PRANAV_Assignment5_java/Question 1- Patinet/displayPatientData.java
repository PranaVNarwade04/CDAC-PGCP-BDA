
public class displayPatientData {
	
    public static void displayPatient(Patient []arr)
    {
    	
    	int n = arr.length;
        System.out.println("Patient Count Admitted: "+Patient.patientCount);
        System.out.println("Name of Hospital: "+Patient.hospitalName);
        
        // Iterating Through Array
        
    	for(int i=0;i<n;i++)
    	{
    		Patient.line();
    		System.out.println("Patient ID: "+arr[i].ID);
        	System.out.println("Patient Name: "+arr[i].name);
        	System.out.println("Patient day of admitted: "+arr[i].days);
        	System.out.println("Patient Charges: "+arr[i].charges);
        	System.out.println("Bill of Patient: "+arr[i].RoomBill);
    	}

    }

}
//"----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"
import java.util.Scanner;

public class Patient {
    // Non-static instance variables
    int ID;
    String name;
    int days;
    int charges;
    int RoomBill; 
    
    // Static variables
    static int patientCount=0;
    static String hospitalName;
 // "----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"
    // Parameterized constructor
    public Patient(int Pid, String Pname, int Pdays, int Pcharges,int PBill)
    {
        ID = Pid;
        name = Pname;
        days = Pdays;
        charges = Pcharges;
        RoomBill = PBill ;
        System.out.println("Object Creation inside Parameterized Constructor is completed");
    }
    
// "----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"
  
    // Static method to print a line
    public static void line()
    {
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------");
    }
    
 // "----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"
    public static void main(String[] args)
    {
    	Scanner s = new Scanner(System.in);
        System.out.println("Enter a Hospital Name for all Patients: ");
        hospitalName = s.next();
        
        System.out.println("Enter Number of Patients to Add: ");
        patientCount=s.nextInt();

    	Patient[]arr = CreatingArray.createArray(hospitalName,patientCount);
        displayPatientData.displayPatient(arr);
        line();
       s.close();
    }
    
 // "----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"
}

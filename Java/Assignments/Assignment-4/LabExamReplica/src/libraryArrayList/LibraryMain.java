package libraryArrayList;
import java.util.*;

public class LibraryMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("========================================Welcome to Book Management System========================================");
        
        ArrayList<LibraryBook> arr = new ArrayList<LibraryBook>();
        BookLogic bl = new BookLogic();
        boolean run = true;
        
        while(run)
        {
        	
            System.out.println("================MENU===============");
            System.out.println(" 1. ADD Book                   :");
            System.out.println(" 2. View All Books             :");
            System.out.println(" 3. Update Status with Book ID :");
            System.out.println(" 4. Remove Book with Book ID   :");
            System.out.println(" 5. Generate Report            :");
            System.out.println(" 6. EXIT                       :");
            LibraryBook.line();
            
            System.out.println("Enter your choice to Perform Operations");
            int choice = sc.nextInt();
           
            switch(choice)
            {
                case 1:
                    bl.addBook(arr);
                    break;
                case 2:
                    bl.ViewAll(arr);
                    break;
                case 3:
                	bl.Update(arr);
                    break;
                case 4:
                    bl.Remove(arr);
                    break;
                case 6:
                	System.out.println("-----------------------------------------------------------------EXITING-----------------------------------------------------------------");
                    run = false;
                    break;
                    
                case 5:
                {
                	System.out.println("-----------------------------------------------------------------Generating Report-----------------------------------------------------------------");
                	bl.generateReport(arr);
                	break;
                }
            }
        }
        sc.close();
    }
}
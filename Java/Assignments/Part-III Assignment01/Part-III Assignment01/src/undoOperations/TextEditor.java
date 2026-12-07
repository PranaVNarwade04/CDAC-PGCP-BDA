package undoOperations;
import java.util.*;

public class TextEditor
{

	
	public static void main(String[] args)
	{
		
		
		Scanner s = new Scanner(System.in);
		LogicTextEditor lt = new LogicTextEditor();
		
		Stack<String>sck = new Stack<>();
		LogicTextEditor.line();
		boolean flag = true;
		
		while(flag)
		{
			LogicTextEditor.line();
			System.out.println("----------MENU------------- ");
			System.out.println("1. Type Action          : ");
			System.out.println("2. Undo Action          : ");
			System.out.println("3. Display Recent Action: ");
			System.out.println("4. Display All Actions  : ");
			System.out.println("5. Is Stack Empty?      : ");
			System.out.println("6. Exit                 : ");
			LogicTextEditor.line();
			
			
			System.out.println("Enter your Choice(1-6): ");
			int choice =s.nextInt();
			switch(choice)
			{
				case 1:
				{
					System.out.println("Enter the Number of Text's You want to Add: ");
					int textNo = s.nextInt();
					
					
					for(int i=0;i<textNo;i++)
					{
						lt.typeText(sck);
					}
					continue;
				}
				
				case 2:
				{
					lt.undoText(sck);
					continue;
				}
				
				case 3:
				{
					lt.displayMostRecent(sck);
					continue;
				}
				
				case 4:
				{
					lt.displayAllActions(sck);
					continue;
				
				}
				
				case 5:
				{
					System.out.println(lt.stackEmpty(sck));
					continue;
				}
				case 6:
				{
					System.out.println("------------------Exiting-------------------------");
					flag=false;
					break;
				}
				
				default:
				{
					System.out.println("Try Again Wrong Input...");
					continue;
				}
			} 
		}
		
		s.close();
	}
}






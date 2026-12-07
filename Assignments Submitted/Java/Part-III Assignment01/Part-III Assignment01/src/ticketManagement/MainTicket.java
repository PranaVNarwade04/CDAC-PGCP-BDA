package ticketManagement;
import java.util.*;

public class MainTicket
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		LogicTicket lt = new LogicTicket();
		
		PriorityQueue<Ticket>que = new PriorityQueue<>();
		boolean flag = true;
		
		while(flag)
		{
			LogicTicket.line();
			System.out.println("-----------------MENU------------");
			System.out.println("1.   Add Ticket                  : ");
			System.out.println("2.   Process Ticket              : ");
			System.out.println("3.   Display Next Ticket in Queue: ");
			System.out.println("4.   Display All Tickets         : ");
			System.out.println("5.   Is Queue Empty?             : ");
			System.out.println("6.   Exit                        : ");
			LogicTicket.line();
			
			
			System.out.println("Enter your Choice(1-6): ");
			int choice =s.nextInt();
			switch(choice)
			{
				case 1:
				{
					System.out.println("Enter the Number of Tickets You want to Add: ");
					int tNumber = s.nextInt();
					
					
					for(int i=0;i<tNumber;i++)
					{
						lt.addTicket(que);
					}
					continue;
				}
				
				case 2:
				{
					lt.processTicket(que);
					continue;
				}
				
				case 3:
				{
					lt.viewTicket(que);
					continue;
				}
				
				case 4:
				{
					lt.displayAll(que);
					continue;
				
				}
				
				case 5:
				{
					System.out.println(lt.isEmpty(que));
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


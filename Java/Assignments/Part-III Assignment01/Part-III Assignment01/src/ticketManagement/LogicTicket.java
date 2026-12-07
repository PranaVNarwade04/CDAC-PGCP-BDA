package ticketManagement;
import java.util.*;

public class LogicTicket
{
	Scanner s = new Scanner(System.in);
	
	public static void line()
	{
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------");
	}

//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	// adding data in Queue
	public void addTicket(PriorityQueue<Ticket>que)
	{
		System.out.println("-------------------Adding new Ticket in Queue------------------");
		System.out.println("Enter the ID of ticket to Add: ");
		int id= s.nextInt();
		
		System.out.println("Name of Customer to Add      : ");
		String name= s.next();
		
		System.out.println("Description                  : ");
		String description= s.next();
		
		Ticket t = new Ticket(id,name,description);
		que.add(t);
		
		System.out.println("Ticket Added Successfully!");
		line();
	}
	
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	
	public void processTicket(PriorityQueue<Ticket>que)
	{
		System.out.println("-------------------Processing Next Ticket in Queue------------------");
		if(isEmpty(que))
		{
			System.out.println("No Tickets Are Pending In Queue");
		}
		else
		{
			Ticket processed=que.poll();
			System.out.println("Ticket with ID: "+processed.ID+ "Processed Successfully !");
		}
		line();
	}

//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	
	public void viewTicket(PriorityQueue<Ticket>que)
	{
		System.out.println("-------------------Displaying Next Ticket in Queue------------------");
		if(isEmpty(que))
		{
			System.out.println("No Tickets Are Pending In Queue");
		}
		else 
		{
			Ticket next=que.peek();
			next.displayDetails();
		}
		line();
	}

//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void displayAll(PriorityQueue<Ticket>que)
	{
		System.out.println("-------------------Displaying All Pending Tickets------------------");
		if(isEmpty(que))
		{
			System.out.println("No Tickets Are Pending In Queue");
		}
			else
			{
			for(Ticket t:que)
			{
				t.displayDetails();
			}
		}
		line();
	}
	
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public boolean isEmpty(PriorityQueue<Ticket>que)
	{
		if(que.size()<=0)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
}

//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
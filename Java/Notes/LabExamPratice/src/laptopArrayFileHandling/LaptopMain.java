package laptopArrayFileHandling;
import java.io.*;
import java.util.*;


public class LaptopMain
{
	public static void main(String[] args) throws IOException
	{
		InventoryManager im= new InventoryManager();
		boolean run=true;
		Scanner sc = new Scanner(System.in);
		ArrayList <Laptop> arr=im.createArray();
		im.saveData(arr);
		System.out.println("=======================================================Laptop Inventory Management==============================");
		
		while(run)
		{
			try
			{
				Laptop.line();
				System.out.println("1.Add Laptop          : ");
				System.out.println("2.View All Laptop     : ");
				System.out.println("3.Delete Laptop by ID : ");
				System.out.println("4.Exit                : ");
				Laptop.line();
				
				System.out.println("Enter your Choice     :  ");
				int choice=sc.nextInt();
				
				switch(choice)
				{
					case 1:
					{
						im.addLaptop();
						break;
					}
					case 2:
					{
						im.View();
						break;
					}
					case 3:
					{
						im.Delete();
						break;
					}
					case 4:
					{
						System.out.println("------------------------------------------------Exiting----------------------------------------------");
						run=false;
						sc.close();
						break;
					}
					default:
					{
						System.out.println("WRONG CHOICE, Enter Choice Again(1-4): ");
						Laptop.line();
					}
				}
				
			}
			catch(ClassNotFoundException c)
			{
				System.out.println(".................................................Class Not Found Error.................................................");
			}
			
			catch(IOException i)
			{
				System.out.println(".................................................Input Output Error.................................................");
			}
			catch(Exception ex)
			{
				System.out.println("--------------------------------------------------Something Went WRONG---------------------------------------------------------------------");
			}
		}
	}
}

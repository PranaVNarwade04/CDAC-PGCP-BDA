package laptopArrayFileHandling;
import java.util.*;
import java.io.*;

public class InventoryManager
{
	Scanner s = new Scanner(System.in);
	
	public ArrayList <Laptop> createArray()
	{
		ArrayList <Laptop> arr=new ArrayList<Laptop>();
		Laptop l1 = new Laptop(101,"Asus","RYZEN7",100000);
		Laptop l2 = new Laptop(102,"HP","INTEL5",70000);
		Laptop l3 = new Laptop(103,"Lenevo","INTEL5",60000);
		
		arr.add(l1);
		arr.add(l2);
		arr.add(l3);

		System.out.println("Inventory with 3 Laptops created Successfully !.........");
		Laptop.line();
		return arr;
	}
	
//-------------------------------------------------------------------------------------------------------------------------------	
	
	public ArrayList <Laptop> loadData() throws IOException, ClassNotFoundException
	{
		FileInputStream fis = new FileInputStream("laptopData.dat");
		ObjectInputStream ois= new ObjectInputStream(fis);
		
		ArrayList <Laptop> arr= (ArrayList<Laptop>) ois.readObject();
		fis.close();
		ois.close();
		return arr;

	}
	
//-------------------------------------------------------------------------------------------------------------------------------
	
	public void saveData(ArrayList <Laptop> arr) throws IOException
	{
		FileOutputStream fos = new FileOutputStream("laptopData.dat");
		ObjectOutputStream oos= new ObjectOutputStream(fos);
		
		oos.writeObject(arr);
		System.out.println("-------------------------------------------------------------Inventory Saved SuccessFully!--------------------------------------------------------------");
		fos.close();
		oos.close();
	}

//-------------------------------------------------------------------------------------------------------------------------------	
	
	public void addLaptop() throws ClassNotFoundException, IOException
	{
		
		System.out.println("Adding New Laptp To Inventory: ");
		ArrayList <Laptop> arr=loadData();
		
		Laptop.line();
		System.out.println("Enter the Laptop ID       : ");
		int id=s.nextInt();
		
		System.out.println("Enter Laptop Model Name   : ");
		String model=s.next();
		
		System.out.println("Enter Laptop Processor    : ");
		String processor=s.next();
		
		System.out.println("Enter the Laptop Price       : ");
		double price=s.nextInt();
		
		Laptop l = new Laptop(id,model,processor,price);
		arr.add(l);
		
		saveData(arr);
		System.out.println("!---------------------------------------------Laptop Added Successfully and Saved In Inventory Successfully !---------------------------------------------");
	}

//-------------------------------------------------------------------------------------------------------------------------------	
	
	public void View() throws ClassNotFoundException, IOException
	{
		ArrayList <Laptop> arr=loadData();
		
		System.out.println("Displaying All Laptops from Inventory : ");
		for(Laptop l:arr)
		{
			l.displayDetails();
		}
	}

//-------------------------------------------------------------------------------------------------------------------------------	

	public void Delete() throws ClassNotFoundException, IOException
	{
		System.out.println("Deleting Laptop From Inventory: ");
		ArrayList <Laptop> arr=loadData();
		
		Laptop.line();
		System.out.println("Enter the Laptop ID to Delete from Inventory : ");
		int id=s.nextInt();
		boolean flag=false;
		
		for(Laptop l:arr)
		{
			if(l.laptopId==id)
			{
				flag=true;
				arr.remove(l);
				break;
				
			}
		}
		
		if(!flag)
		{
			System.out.println("Laptop with ID: "+id+" DOESNT exist in Inventory...!");
		}
		else
		{
			System.out.println("Laptop with ID: "+id+" Deleted from Inventory...!");
			saveData(arr);
		}
	}
}
//-------------------------------------------------------------------------------------------------------------------------------

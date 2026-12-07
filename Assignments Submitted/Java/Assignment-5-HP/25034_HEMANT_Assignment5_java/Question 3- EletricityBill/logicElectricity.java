import java.util.Scanner;
public class logicElectricity {
	
//---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

	public static void line()
	{
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}

	//---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	public ElectricityBill[] CreateArray()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no of cutomer");
		ElectricityBill.Cust_Count = sc.nextInt();
		
		System.out.println("Enter the Board Name: ");
		ElectricityBill.Board_Name = sc.next();
		
		
		ElectricityBill[] arr = new ElectricityBill[ElectricityBill.Cust_Count];
	
		
		for (int i=0;i<arr.length;i++)
		{
			System.out.println("Enter the ID of Customer: ");
			int Cus_num=sc.nextInt();
			
			System.out.println("Enter the Name of Customer: ");
			String Cus_name=sc.next();
			
			System.out.println("Enter the Unit Consumed by Customer: ");
			float Cus_unit=sc.nextFloat();
			
			System.out.println("Enter Unit Price of Bill: ");
			float Cus_price=sc.nextFloat();
			
			float bill = Cus_unit*Cus_price;
			
			arr[i]=new ElectricityBill(Cus_num,Cus_name,Cus_unit,Cus_price,bill);
			line();
			
		}
		sc.close();
		return arr;
	}
	
//---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	
		public static  void display(ElectricityBill[] arr)
		{ 
			System.out.println("<====================================================================================CUSTOMER DETAILS====================================================================================>");
			System.out.println("Customer count:"+ElectricityBill.Cust_Count);
			System.out.println("Electricity Board: "+ElectricityBill.Board_Name);
			line();
			
		 for(int i = 0; i <arr.length; i++) {
			 	
			 
			System.out.println("Customer id:"+ arr[i].Cus_num);
			System.out.println("Customer name:"+ arr[i].Cus_name);
			System.out.println("Customer unit:"+ arr[i].Cus_unit);
			System.out.println("Customer price:"+ arr[i].Cus_price);
			System.out.println("Customer bill:"+ arr[i].bill);
			line();
		
			
		}
		 
	}
		

}

//---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
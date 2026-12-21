
public class ElectricityMain {
	
	public static void main(String[] args)
	{
		logicElectricity ele = new logicElectricity();
		ElectricityBill[] arr = ele.CreateArray();
		logicElectricity.display(arr);

	}

}



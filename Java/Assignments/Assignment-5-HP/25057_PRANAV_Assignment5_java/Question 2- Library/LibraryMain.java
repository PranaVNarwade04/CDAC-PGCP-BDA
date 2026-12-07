package Library;

public class LibraryMain
{
	public static void main(String[] args)
	{
	LibraryLogic l = new LibraryLogic();
	LibraryBase [] arr =l.CreateArray();
	LibraryLogic.display(arr);
	}
}

//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
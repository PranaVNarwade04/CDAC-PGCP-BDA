package musicPlaylist;

public class Music
{
	int ID;
	String title;
	String artistName;
	
	public Music(int ID, String title, String artistName)
	{
		this.ID = ID;
		this.title = title;
		this.artistName = artistName;
	}
	
	public void line()
	{
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
	public void displayDetails()
	{
		line();
		System.out.println("Song ID     : "+ID);
		System.out.println("Song Title  : "+title);
		System.out.println("Artist Name :"+artistName);
		line();
	}
}

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
package musicPlaylist;

public class Playlist
{
	int sid;
	String title;
	String Aname;
	int price;
	
	public Playlist(int sid, String title, String Aname, int price)
	{
		this.sid = sid;
		this.title = title;
		this.Aname = this.Aname;
		this.price = price;
	}
	
	public void displayDetails()
	{
		System.out.println("ID :"+sid);
		System.out.println("Title: "+title);
		System.out.println("Artist Name: "+Aname);
		System.out.println("Price :"+price);
	}
	
}

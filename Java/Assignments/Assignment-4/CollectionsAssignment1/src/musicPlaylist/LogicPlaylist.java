package musicPlaylist;
import java.util.*;

public class LogicPlaylist
{
	Scanner s = new Scanner(System.in);
	
	public void addSong(ArrayList<Playlist>list)
	{
		System.out.println("Enter the number of songs to add: ");
		int num= s.nextInt();
		
		for(int i=0;i<num;i++)
		{
			System.out.println("Enter the ID: ");
			int id =s.nextInt();
			
			System.out.println("Enter the title: ");
			String title=s.next();
			
			System.out.println("Enter the Artist Name: ");
			String name=s.next();
			
			System.out.println("Enter the Price of song: ");
			int price=s.nextInt();
			
			Playlist ob = new Playlist(id,title,name,price);
			
			list.add(ob);
		}
	}
	
	public void displayAll(ArrayList<Playlist>list)
	{
		for(int i=0;i<list.size();i++)
		{
			list[i].
			
			
		}
	}
}

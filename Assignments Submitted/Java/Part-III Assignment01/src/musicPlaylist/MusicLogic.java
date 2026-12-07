package musicPlaylist;
import java.util.*;

public class MusicLogic
{
	// Add Song at Begining
	public void addSongBegining(LinkedList<Music> l)
	{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter Song ID    : ");
		int id = s.nextInt();
		
		System.out.println("Enter Song Name  : ");
		String name=s.next();
		
		System.out.println("Enter Artist Name: ");
		String artistName=s.next();
		
		Music m = new Music(id,name,artistName);
		l.addFirst(m);
		
	}
	
	// Add Song at End
}

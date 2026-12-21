package libraryArrayList;

import java.util.*;

public class BookLogic {
	Scanner s = new Scanner(System.in);

	public void addBook(ArrayList<LibraryBook> arr) {
		try

		{
			System.out.println("Enter ID of Book to Add    : ");
			int id = s.nextInt();

			System.out.println("Enter Title of Book to Add: ");
			String title = s.next();

			System.out.println("Enter Price of Book to Add: ");
			double price = s.nextDouble();

			System.out.println("Enter status of Book      : ");
			String status = s.next();

			if (status.equalsIgnoreCase("Available") || status.equalsIgnoreCase("Issued")) {
				LibraryBook b = new LibraryBook(id, title, price, status);
				arr.add(b);
				System.out.println(
						"!-----------------------------Book ADDED SUCCESSFULLY into Library!-----------------------------");
			} else {
				throw new WrongStatusException("The Status should be 'Available' OR 'Issued' ONLY");
			}
		}

		catch (WrongStatusException w) {
			System.out.println("Wrong STATUS Input Please Try Again! ");
		} catch (Exception e) {
			System.out.println("Wrong Input Please Try Again!");
			s.nextLine();
		}
	}
	
//----------------------------------------------------------------------------------------------------	

	public void ViewAll(ArrayList<LibraryBook> arr) {
		System.out.println("Viewing All Books: ");
		for (LibraryBook b : arr) {
			b.displayBook();
		}
	}
	
//----------------------------------------------------------------------------------------------------	

	public void Update(ArrayList<LibraryBook> arr) {
		System.out.println("Updating Book Status with ID : ");
		boolean found = false;
		System.out.println("Enter ID of Book to Update the Status : ");
		int id = s.nextInt();

		for (LibraryBook b : arr) {
			try {
				if (b.bookId == id) {
					found = true;

					System.out.println("Enter Updated Book status : ");
					String status = s.next();

					if (status.equalsIgnoreCase("Available") || status.equalsIgnoreCase("Issued")) {
						b.status = status;
						System.out.println("Status of Book with ID: " + id + " updated to STATUS: " + status);
					} else {
						throw new WrongStatusException("The Status should be 'Available' OR 'Issued' ONLY");
					}

				}
			}

			catch (WrongStatusException w) {
				System.out.println("Wrong STATUS Input Please Try Again! ");
			} catch (Exception e) {
				System.out.println("Wrong Input Please Try Again!");
				s.nextLine();
			}
		}

		if (!found) {
			System.out.println("Book with ID: " + id + " NOT FOUND! ");
		}

		LibraryBook.line();
	}
	
//----------------------------------------------------------------------------------------------------

	public void Remove(ArrayList<LibraryBook> arr) {
		System.out.println("REMOVING Book Status with ID : ");
		boolean found = false;
		System.out.println("Enter ID of Book to Update the Status : ");
		int id = s.nextInt();

		for (LibraryBook b : arr) {
			if (b.bookId == id) {
				found = true;
				arr.remove(b);

				System.out.println("Book with ID: " + id + " DELETED! ");
				break;
			}
		}

		if (!found) {
			System.out.println("Book with ID: " + id + " NOT FOUND! ");
		}
	}

//----------------------------------------------------------------------------------------------------	
	
	public void generateReport(ArrayList<LibraryBook> arr)
	{
		double maxPrice=0;
		double availSum=0;
		String title = null;
		
		for(LibraryBook b:arr)
		{
			if(maxPrice<b.price)
			{
				maxPrice=b.price;
				title=b.title;
			}
			
			if(b.status.equals("Available"))
			{
				availSum=availSum+b.price;	
			}
		}

		System.out.println("Book with Maximum Price: "+title+" with price: "+maxPrice);
		System.out.println("Sum of all Books with Available status books : "+availSum);
		LibraryBook.line();
	}
}

//----------------------------------------------------------------------------------------------------

package bookManagementSystem;
import java.sql.*;
import java.util.*;


public class Book
{
	public static void line()
	{
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------");
	}
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException
	{
		Scanner sc = new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC", "root", "bigdata");
		// Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC","pranav","root");
		boolean runMain=true;
		System.out.println("=================================================BOOK MANAGEMENT SYSTEM================================================================");
		
		while(runMain)
		{
			line();
			BookMenu.displayMenu();
			System.out.println("Enter your Choice: ");
			int choice = sc.nextInt();
			String q;
			
			switch(choice)
			{
			case 1:
				{
					System.out.println("------------------------------------------Adding Book-----------------------------------------------------");
					q="INSERT INTO BOOK VALUES(?,?,?,?,?)";
					PreparedStatement pmt = con.prepareStatement(q);
					
					System.out.println("Enter Book ID: ");
					int id = sc.nextInt();
					sc.nextLine(); 

					System.out.println("Enter Book Name: ");
					String name=sc.next();
					
					System.out.println("Enter Book Author: ");
					String author=sc.next();
					
					System.out.println("Enter Price of Book: ");
					double price=sc.nextDouble();
					
					System.out.println("Enter of Quantity of Books: ");
					int quantity=sc.nextInt();
					
					pmt.setInt( 1,id);
					pmt.setString(2,name);
					pmt.setString( 3,author);
					pmt.setDouble( 4,price);
					pmt.setInt(5,quantity);
					
					pmt.executeUpdate();
					System.out.println("Book with Book ID: "+id+" Inserting in Table SUCCESSFULLY!");
					line();
					break;
				}
			case 2:
				{
					System.out.println("------------------------------------------UPDATING Book details-----------------------------------------------------");
					
					System.out.println("Enter the Book ID to Update  : ");
					int id = sc.nextInt(); 
					
					System.out.println("Enter the Updated Book Name  : ");
					String name = sc.next(); 
					
					System.out.println("Enter the Updated Book Author: ");
					String author = sc.next();
					
					System.out.println("Enter the Updated Price      : ");
					double price = sc.nextDouble(); 
					
					System.out.println("Enter the updated Quantity   : ");
					int quantity = sc.nextInt(); 
					
					line();
					
					String q1="UPDATE BOOK SET NAME=? WHERE ID=?"; 
					String q2="UPDATE BOOK SET AUTHOR=? WHERE ID=?";
					String q3="UPDATE BOOK SET PRICE=? WHERE ID= ?";
					String q4="UPDATE BOOK SET QUANTITY=? WHERE ID= ?";
					
					PreparedStatement pmt1 = con.prepareStatement(q1);
					PreparedStatement pmt2 = con.prepareStatement(q2);
					PreparedStatement pmt3 = con.prepareStatement(q3);
					PreparedStatement pmt4 = con.prepareStatement(q4);
					
					pmt1.setString(1,name);
					pmt1.setInt(2,id);
					
					pmt2.setString(1,author);
					pmt2.setInt(2,id);
					
					pmt3.setDouble(1,price);
					pmt3.setInt(2,id);
					
					pmt4.setInt(1,quantity);
					pmt4.setInt(2,id);
					
					int row=pmt1.executeUpdate();
					
					if(row>0)
					{
						pmt2.executeUpdate();
						pmt3.executeUpdate();
						pmt4.executeUpdate();
						System.out.println("The Book with ID: "+id+" UPDATED SUCCESSFULLY!");
					}
						
					else
					{
						System.out.println("Book with ID: "+id+" NOT FOUND!");
					}
					line();
					break;
				}
			case 3:
				{
					System.out.println("------------------------------------------Deleting Book-----------------------------------------------------");
					q="DELETE FROM BOOK WHERE ID=?";
					System.out.println("Enter the Book ID to DELETE : ");
					int id = sc.nextInt(); 
					
					PreparedStatement pmt=con.prepareStatement(q);
					
					pmt.setInt(1, id);
					pmt.executeUpdate();
					
					System.out.println("The Book with ID: "+id+" DELETED from Table SUCCESSFULLY!");
					line();
					break;
				}
			case 5:
				{
					System.out.println("------------------------------------------VIEWING Book-----------------------------------------------------");
					q="SELECT * FROM BOOK WHERE ID=?";
					System.out.println("Enter the Book ID to VIEW : ");
					int id = sc.nextInt(); 
					
					PreparedStatement pmt=con.prepareStatement(q);
					
					pmt.setInt(1, id);
					ResultSet rs1=pmt.executeQuery();
					
					if(rs1.next())
					{
						line();
						System.out.println("ID       : "+rs1.getInt(1));
						System.out.println("Title    : "+rs1.getString(2));
						System.out.println("Author   : "+rs1.getString(3));
						System.out.println("Price    : "+rs1.getDouble(4));
						System.out.println("Quantity : "+rs1.getInt(5));
						line();
						
						System.out.println("The Book with ID: "+id+" VIEWED SUCCESSFULLY!");
					}
					else 
					{
						System.out.println("Book with ID: "+id+" NOT FOUND!");
					}
					line();
					break;
				}
			case 4:
				{
					System.out.println("------------------------------------------VIEWING ALL Book-----------------------------------------------------");
					q="SELECT * FROM  BOOK";
					PreparedStatement pmt = con.prepareStatement(q);
					ResultSet rs =pmt.executeQuery();
					
					while(rs.next())
					{
						System.out.println("ID       : "+rs.getInt(1));
						System.out.println("Title    : "+rs.getString(2));
						System.out.println("Author   : "+rs.getString(3));
						System.out.println("Price    : "+rs.getDouble(4));
						System.out.println("Quantity : "+rs.getInt(5));
						line();
						
					}
					
					System.out.println("ALL BOOKS VIEWED SUCCESSFULLY!");
					line();
					break;
				} 
			case 6:
				{
					System.out.println("=======================================================EXITING=======================================");
					runMain=false;
					break;
				}
			default:
				{
					System.out.println("WRONG INPUT, Try Again!...");
					break;
				}
			}
		}
	}
}

//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

//# JDBC – Assignment: PreparedStatement CRUD Operations Using Book Object
//
//Assignment No.: JDBC Assignment 1\
//Topic: JDBC PreparedStatement – Insert, Update, Delete and Select Operations\
//Difficulty: Easy to Medium
//
//## Problem Statement: Book Management System
//
//Develop a Java application using JDBC PreparedStatement to perform CRUD operations on a Book Management System.
//
//Create a `Book` class to represent book details and perform all database operations using JDBC PreparedStatement.
//
//### 1. Database Table Creation
//
//Create a database table named `book`.
//
//```
//CREATE TABLE book (
//    book_id INT PRIMARY KEY,
//    book_name VARCHAR(100),
//    author VARCHAR(100),
//    price DOUBLE,
//    quantity INT
//);
//```
//
//### 2. Book Class
//
//Create a Java class named `Book` with the following attributes:
//
//| Attribute | Data type |
//| --------- | --------- |
//| bookId    | int       |
//| bookName  | String    |
//| author    | String    |
//| price     | double    |
//| quantity  | int       |
//
//Include the following:
//
//- Parameterized constructor.
//- Default constructor (if required).
//- Appropriate getter and setter methods.
//
//### 3. CRUD Operations Using PreparedStatement
//
//Implement the following operations:
//
//1\. Insert Book
//
//- Accept book details from the user.
//- Create a `Book` object.
//- Insert the book details into the database using `PreparedStatement`.
//- Display an appropriate success message.
//
//2\. Update Book
//
//- Accept the book ID and new book details.
//- Update the book name, author, price and quantity based on the book ID.
//- Use PreparedStatement.
//
//3\. Delete Book
//
//- Accept a book ID from the user.
//- Delete the corresponding book record from the database.
//- Display a message if the book is found and deleted; otherwise, display an appropriate message.
//
//4\. Display All Books
//
//- Retrieve all book records from the database.
//- Display the details of all books in a tabular format.
//
//5\. Search Book by ID
//
//- Accept a book ID.
//- Retrieve and display the corresponding book details.
//- Display an appropriate message if the book is not available.
//
//### 4. Technical Requirements
//
//1. Use Java JDBC.
//2. Use `PreparedStatement` for all INSERT, UPDATE, DELETE and SELECT operations.
//3. Use `ResultSet` to retrieve records.
//4. Use a separate method for each CRUD operation.
//5. Pass the `Book` object as an argument to the insert and update methods.
//6. Use `executeUpdate()` for INSERT, UPDATE and DELETE.
//7. Use `executeQuery()` for SELECT operations.
//8. Close database resources appropriately.
//
//### 5. Expected Class Structure
//
//```
//BookManagement
//    |
//    |-- Book.java
//    |
//    |-- DBConnection.java
//    |
//    |-- BookDAO.java
//    |
//    |-- BookMain.java
//```
//
//### 6. Expected Output
//
//```
//===== BOOK MANAGEMENT SYSTEM =====
//
//1. Add Book
//2. Update Book
//3. Delete Book
//4. Display All Books
//5. Search Book by ID
//6. Exit
//
//Enter your choice: 1
//
//Enter Book ID: 101
//Enter Book Name: Java Programming
//Enter Author: James Gosling
//Enter Price: 650
//Enter Quantity: 10
//
//Book inserted successfully!
//```
//
//Update operation:
//
//```
//Enter Book ID to update: 101
//Enter New Price: 750
//Enter New Quantity: 15
//
//Book updated successfully!
//```
//
//Display all books:
//
//```
//Book ID    Book Name             Author          Price    Quantity
//101        Java Programming      James Gosling   750      15
//102        Python Basics         John Smith      550      20
//103        Database Systems      Korth           800      12
//```
//
//Delete operation:
//
//```
//Enter Book ID to delete: 102
//
//Book deleted successfully!
//```
//
//Submission: Submit all Java source files and the SQL table creation script.
//
//Important: All database operations must use `PreparedStatement`. Do not use `Statement` for CRUD operations.
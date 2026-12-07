package tryandLearn;

import java.sql.*;
import java.util.*;

public class jdbc_object {
	public static void main(String[] args) throws SQLException, ClassNotFoundException
	{
		
		Scanner sc = new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
	   	Connection con =	DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","cdacacts");
	   	
//	   	1\. Insert Book
//
//	   	- Accept book details from the user.
//	   	- Create a `Book` object.
//	   	- Insert the book details into the database using `PreparedStatement`.
//	   	- Display an appropriate success message.
	   	
		String q1 = "INSERT INTO Book VALUES(?,?,?,?,?)";
		PreparedStatement ps= con.prepareStatement(q1);
		
		 System.out.print("Enter Book ID: ");
         int id = sc.nextInt();
         sc.nextLine();

         System.out.print("Enter Book Name: ");
         String name = sc.nextLine();

         System.out.print("Enter Author: ");
         String author = sc.nextLine();

         System.out.print("Enter Price: ");
         double price = sc.nextDouble();

         System.out.print("Enter Quantity: ");
         int quantity = sc.nextInt();

		ps.setInt(1,id);
        ps.setString(2, name);
        ps.setString(3, author);
        ps.setDouble(4, price);
        ps.setInt(5, quantity);
        
        ps.executeUpdate();
        System.out.println("succesfully entered");
        
        Display();
		
    }
	
	public static void Display() throws ClassNotFoundException, SQLException
	{
        System.out.println("-----------------------------------------------");
		Class.forName("com.mysql.cj.jdbc.Driver");
	   	Connection con =	DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","cdacacts");
        
        
        String q2 = "SELECT * FROM Book";
		PreparedStatement ps2= con.prepareStatement(q2);
	
		ResultSet rs= ps2.executeQuery();
		while(rs.next())
		{
            System.out.println(
                    rs.getInt(1) + "  " +
                    rs.getString(2) + "  " +
                    rs.getString(3) + "  " +
                    rs.getDouble(4) + "  " +
                    rs.getInt(5)
                );
		}

	}

}

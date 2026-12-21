package libraryArrayList;

public class WrongStatusException extends Exception
{
    public WrongStatusException(String message)
    {
        super(message);
    }
}

//------------------------------------------------------------------------------------------------------------------------------

/*
Question 2: Collections – Library Book Inventory (20 Marks)
Topic: Menu-Driven ArrayList CRUD + Custom Business Logic

1. Create Class: LibraryBook (3 Marks)

Instance Variables: bookId (int), title (String), price (double), status (String - values can be "Available" or "Issued").

Parameterized constructor and a displayBook() method.

2. Main Execution & Menu (3 Marks)

Initialize Scanner and ArrayList<LibraryBook>.

Create a while loop with options: Add, View All, Update Status, Remove, Generate Report, Exit.

3. CRUD Operations (8 Marks)

Add: Accept inputs and add a new book to the list. (Assume IDs are entered uniquely).

View All: Loop and display all books.

Update Status: Ask for bookId. If found, ask the user to type the new status and update the object. If not found, print "Book Not Found".

Remove: Ask for bookId. If found, remove it safely. If not, print "Book Not Found".

4. Business Logic Report (6 Marks)

Method generateReport(): Analyze the ArrayList and print two things:

The total sum of the price of only the books that have the status "Available".

The title and price of the most expensive book currently in the ArrayList (regardless of status).*/
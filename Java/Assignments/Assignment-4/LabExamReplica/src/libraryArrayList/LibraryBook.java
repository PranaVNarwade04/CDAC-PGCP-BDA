package libraryArrayList;

public class LibraryBook {
    int bookId;
    String title;
    double price;
    String status;
    
    public LibraryBook(int bookId, String title, double price, String status) {
        this.bookId = bookId;
        this.title = title;
        this.price = price;
        this.status = status;
    }
    
    public static void line()
    {
        System.out.println("-------------------------------------------------------------------------");
    }
    
    public void displayBook() {
        System.out.println("========================================BOOK DETAILS========================================");
        System.out.println("Book ID         : " + bookId);
        System.out.println("Book Title      : " + title);
        System.out.println("Book Price      : " + price);
        System.out.println("Book Status     : " + status);
        LibraryBook.line();
    }
}
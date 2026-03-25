class LibraryBook {
    String title;
    String author;
    double price;
    String customerName;
    boolean availability;
    
    LibraryBook(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
        customerName = "";
        availability = true;
    }
    
    void borrowBook(String customer) {
        if (availability) {
            customerName = customer;
            availability = false;
        }
    }
    
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Available: " + availability);
        if (!availability) {
            System.out.println("Borrowed by: " + customerName);
        }
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        LibraryBook book = new LibraryBook("Learn Java", "Jane Doe", 29.99);
        book.display();
        book.borrowBook("John Smith");
        book.display();
    }
}

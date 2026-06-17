
package librarysystem;

public class Book {private String isbn;
    private String title;
    private String author;
    private boolean available;

    // Constructor 1 — overload without author
    public Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
        this.author = "Unknown";
        this.available = true;
    }

    // Constructor 2 — overload with author
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public String getIsbn()        { return isbn; }
    public String getTitle()       { return title; }
    public String getAuthor()      { return author; }
    public boolean isAvailable()   { return available; }

    public void setIsbn(String isbn)       { this.isbn = isbn; }
    public void setTitle(String title)     { this.title = title; }
    public void setAuthor(String author)   { this.author = author; }
    public void setAvailable(boolean available) { this.available = available; }

    public String toString() {
        String status = available ? "Available" : "On Loan";
        return String.format("Book[ISBN=%s, Title=%s, Author=%s, Status=%s]",
                isbn, title, author, status);
    }
    
}

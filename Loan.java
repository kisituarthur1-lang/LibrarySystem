/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarysystem;

/**
 *
 * @author HP DIL
 */
public class Loan {private Member member;
    private Book book;
    private java.util.Date borrowDate;
    private java.util.Date dueDate;

    public Loan(Member member, Book book, java.util.Date borrowDate, java.util.Date dueDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Member getMember()           { return member; }
    public Book getBook()                { return book; }
    public java.util.Date getBorrowDate() { return borrowDate; }
    public java.util.Date getDueDate()    { return dueDate; }

    public void setDueDate(java.util.Date dueDate) { this.dueDate = dueDate; }

    public String toString() {
        java.text.SimpleDateFormat fmt = new java.text.SimpleDateFormat("dd-MM-yyyy");
        return String.format("Loan[Member=%s, Book=%s, Borrowed=%s, Due=%s]",
                member.getName(), book.getTitle(),
                fmt.format(borrowDate), fmt.format(dueDate));
    }
    
}

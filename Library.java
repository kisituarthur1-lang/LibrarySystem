/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarysystem;

/**
 *
 * @author HP DIL
 */
public class Library {private java.util.ArrayList<Book> books;
    private java.util.ArrayList<Member> members;
    private java.util.ArrayList<Loan> activeLoans;

    public Library() {
        books = new java.util.ArrayList<Book>();
        members = new java.util.ArrayList<Member>();
        activeLoans = new java.util.ArrayList<Loan>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    /**
     * Lends a book to a member if the book is currently available.
     * Rejects the operation gracefully if the book is already on loan.
     */
    public boolean lendBook(Member member, Book book, java.util.Date borrowDate, java.util.Date dueDate) {
        if (!book.isAvailable()) {
            System.out.println("  [REJECTED] \"" + book.getTitle()
                    + "\" is already on loan and cannot be lent again.");
            return false;
        }

        Loan loan = new Loan(member, book, borrowDate, dueDate);
        book.setAvailable(false);
        member.addLoan(loan);
        activeLoans.add(loan);

        System.out.println("  [OK] \"" + book.getTitle() + "\" lent to " + member.getName() + ".");
        return true;
    }

    /**
     * Returns a book, ending its active loan.
     */
    public boolean returnBook(Book book) {
        Loan loanToRemove = null;
        for (int i = 0; i < activeLoans.size(); i++) {
            Loan loan = activeLoans.get(i);
            if (loan.getBook() == book) {
                loanToRemove = loan;
                break;
            }
        }

        if (loanToRemove == null) {
            System.out.println("  [REJECTED] \"" + book.getTitle() + "\" is not currently on loan.");
            return false;
        }

        book.setAvailable(true);
        loanToRemove.getMember().removeLoan(loanToRemove);
        activeLoans.remove(loanToRemove);

        System.out.println("  [OK] \"" + book.getTitle() + "\" returned by " + loanToRemove.getMember().getName() + ".");
        return true;
    }

    /**
     * Searches for a book by title (case-insensitive, partial match).
     */
    public Book searchByTitle(String title) {
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                return b;
            }
        }
        return null;
    }

    public void printState() {
        System.out.println("\n  --- Books ---");
        for (int i = 0; i < books.size(); i++) {
            System.out.println("    " + books.get(i));
        }

        System.out.println("\n  --- Members ---");
        for (int i = 0; i < members.size(); i++) {
            System.out.println("    " + members.get(i));
        }

        System.out.println("\n  --- Active Loans ---");
        if (activeLoans.isEmpty()) {
            System.out.println("    (none)");
        } else {
            for (int i = 0; i < activeLoans.size(); i++) {
                System.out.println("    " + activeLoans.get(i));
            }
        }
    }
    
}

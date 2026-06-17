/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarysystem;

/**
 *
 * @author HP DIL
 */
public class LibraryDemo {public static void main(String[] args) {
        Library library = new Library();

        // Create two members
        Member alice = new Member("M001", "Alice Namugga");
        Member bob   = new Member("M002", "Bob Okello");
        library.registerMember(alice);
        library.registerMember(bob);

        // Create three books (using both overloaded constructors)
        Book book1 = new Book("ISBN001", "Things Fall Apart", "Chinua Achebe");
        Book book2 = new Book("ISBN002", "Half of a Yellow Sun", "Chimamanda Ngozi Adichie");
        Book book3 = new Book("ISBN003", "Weep Not, Child"); // uses overload without author

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        System.out.println("============================================");
        System.out.println("        LIBRARY STATE -- BEFORE             ");
        System.out.println("============================================");
        library.printState();

        java.util.Date today = new java.util.Date();
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.add(java.util.Calendar.DAY_OF_MONTH, 14);
        java.util.Date twoWeeksLater = cal.getTime();

        System.out.println("\n============================================");
        System.out.println("        PERFORMING LOAN OPERATIONS          ");
        System.out.println("============================================\n");

        // Alice borrows book1 -- should succeed
        library.lendBook(alice, book1, today, twoWeeksLater);

        // Bob borrows book2 -- should succeed
        library.lendBook(bob, book2, today, twoWeeksLater);

        // Alice tries to borrow book1 again while Bob has it on loan? No -- 
        // Bob tries to borrow book1 while it's already on loan to Alice -- should be REJECTED
        library.lendBook(bob, book1, today, twoWeeksLater);

        // Alice returns book1 -- should succeed
        library.returnBook(book1);

        // Now Bob can borrow book1 since it was returned -- should succeed
        library.lendBook(bob, book1, today, twoWeeksLater);

        // Search demonstration
        System.out.println("\n--- Search Demonstration ---");
        Book found = library.searchByTitle("yellow sun");
        if (found != null) {
            System.out.println("  Found: " + found);
        } else {
            System.out.println("  No book found with that title.");
        }

        System.out.println("\n============================================");
        System.out.println("        LIBRARY STATE -- AFTER              ");
        System.out.println("============================================");
        library.printState();
    }
    
}

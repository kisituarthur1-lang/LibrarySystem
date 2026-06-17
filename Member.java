/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarysystem;

/**
 *
 * @author HP DIL
 */
public class Member {private String memberId;
    private String name;
    private java.util.ArrayList<Loan> loans;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.loans = new java.util.ArrayList<Loan>();
    }

    public String getMemberId() { return memberId; }
    public String getName()     { return name; }
    public java.util.ArrayList<Loan> getLoans() { return loans; }

    public void setMemberId(String memberId) { this.memberId = memberId; }
    public void setName(String name)         { this.name = name; }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }

    public String toString() {
        return String.format("Member[ID=%s, Name=%s, ActiveLoans=%d]",
                memberId, name, loans.size());
    }
    
}

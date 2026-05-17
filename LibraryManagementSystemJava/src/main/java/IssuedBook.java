/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
import java.time.LocalDate;

public class IssuedBook {
    private Book book;
    private String memberName;
    private LocalDate issueDate;

    public IssuedBook(Book book, String memberName) {
        this.book = book;
        this.memberName = memberName;
        this.issueDate = LocalDate.now();
    }

    public Book getBook() { return book; }
    public String getMemberName() { return memberName; }
    public LocalDate getIssueDate() { return issueDate; }

    @Override
    public String toString() {
        return book + " | Issued To: " + memberName + " | Date: " + issueDate;
    }
}

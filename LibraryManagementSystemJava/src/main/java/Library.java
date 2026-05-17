/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<IssuedBook> issuedBooks = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void addBook() {
        System.out.print("Enter Book ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author Name: ");
        String author = scanner.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("✅ Book added successfully!");
    }

    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library yet!");
            return;
        }
        System.out.println("\n=== All Books ===");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void searchBook() {
        System.out.print("Enter Book ID or Title: ");
        String search = scanner.nextLine().toLowerCase();

        boolean found = false;
        for (Book book : books) {
            if (String.valueOf(book.getId()).equals(search) || 
                book.getTitle().toLowerCase().contains(search)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("❌ Book not found!");
        }
    }

    public void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Member Name: ");
        String memberName = scanner.nextLine();

        for (Book book : books) {
            if (book.getId() == id) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    issuedBooks.add(new IssuedBook(book, memberName));
                    System.out.println("✅ Book issued successfully to " + memberName);
                    return;
                } else {
                    System.out.println("❌ Book is already issued!");
                    return;
                }
            }
        }
        System.out.println("❌ Book not found!");
    }

    public void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Book book : books) {
            if (book.getId() == id && !book.isAvailable()) {
                book.setAvailable(true);
                
                // Remove from issued books
                issuedBooks.removeIf(ib -> ib.getBook().getId() == id);
                
                System.out.println("✅ Book returned successfully!");
                return;
            }
        }
        System.out.println("❌ Book not found or already available!");
    }

    public void viewIssuedBooks() {
        if (issuedBooks.isEmpty()) {
            System.out.println("No books currently issued.");
            return;
        }
        System.out.println("\n=== Issued Books ===");
        for (IssuedBook ib : issuedBooks) {
            System.out.println(ib);
        }
    }
}

//DAY11 => PROJECT 2

package DAY11_PROJECT;


import java.util.Scanner;

class Book {
    String bookId;
    String title;
    String author;
    boolean isIssued;

   
    void readData(Scanner sc) {
        System.out.print("Enter Book ID: ");
        bookId = sc.nextLine().trim();

        System.out.print("Enter Book Title: ");
        title = sc.nextLine().trim();

        System.out.print("Enter Author Name: ");
        author = sc.nextLine().trim();

        isIssued = false;
    }

   
    void issueBook() {
        if (isIssued) {
            System.out.println("Book is already issued.");
        } else {
            isIssued = true;
            System.out.println("Book issued successfully.");
        }
    }


    void returnBook() {
        if (!isIssued) {
            System.out.println("Book is already available.");
        } else {
            isIssued = false;
            System.out.println("Book returned successfully.");
        }
    }


    void displayBook() {
        System.out.println("\nBOOK DETAILS");
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);

        if (isIssued) {
            System.out.println("Book Status: Issued");
        } else {
            System.out.println("Book Status: Available");
        }
    }
}

public class BookDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        Book book1 = new Book();
        Book book2 = new Book();

        System.out.println("Enter Details of Book 1");
        book1.readData(sc);

        System.out.println("\nEnter Details of Book 2");
        book2.readData(sc);

      
        System.out.println("\n--- Operations on Book 1 ---");
        book1.issueBook();
        book1.displayBook();


        book1.issueBook();

        book1.returnBook();
        book1.displayBook();

        book1.returnBook();


        System.out.println("\n--- Operations on Book 2 ---");
        book2.displayBook();
        book2.issueBook();
        book2.displayBook();

       
    }
}
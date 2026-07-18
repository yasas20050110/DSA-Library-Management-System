// Java Program to Illustrate Book Class
// Stores information about a single book

import java.util.Scanner;

public class book {

    // Book Details
    public int sNo;
    public String bookName;
    public String authorName;
    public int bookQty;
    public int bookQtyCopy;

    Scanner input = new Scanner(System.in);

    // Constructor
    public book() {

        System.out.print("Enter Serial No of Book: ");
        this.sNo = input.nextInt();
        input.nextLine();

        System.out.print("Enter Book Name: ");
        this.bookName = input.nextLine();

        System.out.print("Enter Author Name: ");
        this.authorName = input.nextLine();

        System.out.print("Enter Quantity of Books: ");
        this.bookQty = input.nextInt();

        // Available copies initially equal total quantity
        this.bookQtyCopy = this.bookQty;
    }
}
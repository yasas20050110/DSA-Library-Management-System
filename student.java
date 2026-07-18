// Java Program to Illustrate Student Class
// Stores information about a single student

import java.util.Scanner;

public class student {

    // Student Details
    String studentName;
    String regNum;

    // Array to store borrowed books
    // Maximum 3 books can be borrowed
    book borrowedBooks[] = new book[3];

    // Number of books currently borrowed
    public int booksCount = 0;

    Scanner input = new Scanner(System.in);

    // Constructor
    public student() {

        System.out.print("Enter Student Name: ");
        this.studentName = input.nextLine();

        System.out.print("Enter Registration Number: ");
        this.regNum = input.nextLine();
    }
}
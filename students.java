// Java Program to Illustrate students Class
// To Do all the Operations related to students:
// add Students, check-in books, check-out books, ValidStudent

import java.util.LinkedList;
import java.util.Scanner;

public class students {

    // Creating objects of Scanner and students class
    Scanner input = new Scanner(System.in);
    student theStudents[] = new student[50];

    public static int count = 0;

    // Linked List to store borrow history
    LinkedList<book> borrowHistory = new LinkedList<>();

    // Method 1
    // To add student
    public void addStudent(student s) {

        for (int i = 0; i < count; i++) {

            if (s.regNum.equalsIgnoreCase(theStudents[i].regNum)) {

                System.out.println(
                        "Student of Reg Num " + s.regNum
                        + " is Already Registered.");

                return;
            }
        }

        if (count < 50) {
            theStudents[count] = s;
            count++;
        } else {
            System.out.println("Maximum Student Limit Reached.");
        }
    }

    // Method 2
    // Displaying all students
    public void showAllStudents() {

        System.out.println("Student Name\t\tReg Number");

        for (int i = 0; i < count; i++) {

            System.out.println(theStudents[i].studentName
                    + "\t\t"
                    + theStudents[i].regNum);
        }
    }

    // Method 3
    // To check the Student
    public int isStudent() {

        //input.nextLine();

        System.out.println("Enter Reg Number:");

        String regNum = input.nextLine();

        for (int i = 0; i < count; i++) {

            if (theStudents[i].regNum.equalsIgnoreCase(regNum)) {
                return i;
            }
        }

        System.out.println("Student is not Registered.");
        System.out.println("Get Registered First.");

        return -1;
    }

    // Method 4
    // To check out the book
    public void checkOutBook(books book) {

        int studentIndex = this.isStudent();

        if (studentIndex != -1) {

            book.showAllBooks();

            book b = book.checkOutBook();

            if (b != null) {

                if (theStudents[studentIndex].booksCount < 3) {

                    theStudents[studentIndex].borrowedBooks[
                            theStudents[studentIndex].booksCount] = b;

                    theStudents[studentIndex].booksCount++;

                    // Add borrowed book to LinkedList
                    borrowHistory.add(b);

                    System.out.println("Book Borrowed Successfully.");

                    return;

                } else {

                    System.out.println(
                            "Student Cannot Borrow More Than 3 Books.");

                    return;
                }
            }

            System.out.println("Book is Not Available.");
        }
    }

    // Method 5
    // To return the book
    public void checkInBook(books book) {

        int studentIndex = this.isStudent();

        if (studentIndex != -1) {

            System.out.println(
                    "S.No\t\tBook Name\t\tAuthor Name");

            student s = theStudents[studentIndex];

            for (int i = 0; i < s.booksCount; i++) {

                if (s.borrowedBooks[i] != null) {

                    System.out.println(
                            s.borrowedBooks[i].sNo + "\t\t"
                            + s.borrowedBooks[i].bookName + "\t\t"
                            + s.borrowedBooks[i].authorName);
                }
            }

            System.out.println(
                    "Enter Serial Number of Book to be Checked In:");

            int sNo = input.nextInt();

            for (int i = 0; i < s.booksCount; i++) {

                if (s.borrowedBooks[i] != null
                        && sNo == s.borrowedBooks[i].sNo) {

                    book.checkInBook(s.borrowedBooks[i]);

                    s.borrowedBooks[i] = null;

                    System.out.println("Book Returned Successfully.");

                    return;
                }
            }

            System.out.println("Book of Serial No " + sNo + " Not Found.");
        }
    }

    // Method 6
    // Display Borrow History (LinkedList)
    public void showBorrowHistory() {

        System.out.println("\n========== BORROW HISTORY ==========");

        if (borrowHistory.isEmpty()) {

            System.out.println("No Borrow History Available.");
            return;
        }

        System.out.println("S.No\tBook Name\tAuthor");

        for (book b : borrowHistory) {

            System.out.println(
                    b.sNo + "\t"
                    + b.bookName + "\t"
                    + b.authorName);
        }
    }
}
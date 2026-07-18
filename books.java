// Java Program to Illustrate books class
// To Do all the Operations related to Books such as
// add, check-in, check-out, Valid books, Update books

import java.util.Scanner;

public class books {

    // Class data members
    book theBooks[] = new book[50];
    public static int count;

    Scanner input = new Scanner(System.in);

    // Method 1
    // To compare books
    public int compareBookObjects(book b1, book b2) {

        // If book name matches
        if (b1.bookName.equalsIgnoreCase(b2.bookName)) {

            System.out.println("Book of this Name Already Exists.");
            return 0;
        }

        // If book serial matches
        if (b1.sNo == b2.sNo) {

            System.out.println("Book of this Serial No Already Exists.");
            return 0;
        }

        return 1;
    }

    // Method 2
    // To add book
    public void addBook(book b) {

        for (int i = 0; i < count; i++) {

            if (this.compareBookObjects(b, this.theBooks[i]) == 0)
                return;
        }

        if (count < 50) {

            theBooks[count] = b;
            count++;

        } else {

            System.out.println("No Space to Add More Books.");
        }
    }

    // Method 3
    // To search book by serial number
    public void searchBySno() {

        System.out.println("\n\t\tSEARCH BY SERIAL NUMBER");

        System.out.print("Enter Serial No of Book: ");
        int sNo = input.nextInt();

        int flag = 0;

        System.out.println("S.No\tName\tAuthor\tAvailable Qty\tTotal Qty");

        for (int i = 0; i < count; i++) {

            if (sNo == theBooks[i].sNo) {

                System.out.println(
                        theBooks[i].sNo + "\t"
                        + theBooks[i].bookName + "\t"
                        + theBooks[i].authorName + "\t"
                        + theBooks[i].bookQtyCopy + "\t\t"
                        + theBooks[i].bookQty);

                flag++;
                return;
            }
        }

        if (flag == 0)
            System.out.println("No Book for Serial No " + sNo + " Found.");
    }


    // Method 5
    // Display all books
    public void showAllBooks() {

        System.out.println("\n\t\tSHOWING ALL BOOKS");

        System.out.println("S.No\tName\tAuthor\tAvailable Qty\tTotal Qty");

        for (int i = 0; i < count; i++) {

            System.out.println(
                    theBooks[i].sNo + "\t"
                    + theBooks[i].bookName + "\t"
                    + theBooks[i].authorName + "\t"
                    + theBooks[i].bookQtyCopy + "\t\t"
                    + theBooks[i].bookQty);
        }
    }


    // Method 7
    // Menu
    public void dispMenu() {

        System.out.println("--------------------------------------------------------------");
        System.out.println("Press 1 to Add New Book");;
        System.out.println("Press 2 to Search Book");
        System.out.println("Press 3 to Show All Books");
        System.out.println("Press 4 to Register Student");
        System.out.println("Press 5 to Show Registered Students");
        System.out.println("Press 6 to Check Out Book");
        System.out.println("Press 7 to Check In Book");
        System.out.println("Press 8 to View Borrow History");
        System.out.println("Press 0 to Exit");
        System.out.println("--------------------------------------------------------------");
        System.out.print("Enter Choice : ");
    }

    // Method 8
    // Check availability
    public int isAvailable(int sNo) {

        for (int i = 0; i < count; i++) {

            if (sNo == theBooks[i].sNo) {

                if (theBooks[i].bookQtyCopy > 0) {

                    System.out.println("Book is Available.");
                    return i;
                }

                System.out.println("Book is Unavailable.");
                return -1;
            }
        }

        System.out.println("No Book of Serial Number " + sNo + " Found.");

        return -1;
    }

    // Method 9
    // Check out book
    public book checkOutBook() {

        System.out.print("Enter Serial No of Book to be Checked Out: ");

        int sNo = input.nextInt();

        int bookIndex = isAvailable(sNo);

        if (bookIndex != -1) {

            theBooks[bookIndex].bookQtyCopy--;

            return theBooks[bookIndex];
        }

        return null;
    }

    // Method 10
    // Check in book
    public void checkInBook(book b) {

        for (int i = 0; i < count; i++) {

            if (b.equals(theBooks[i])) {

                theBooks[i].bookQtyCopy++;

                return;
            }
        }
    }
}
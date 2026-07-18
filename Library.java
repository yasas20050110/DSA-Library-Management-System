import java.util.Scanner;

// This Is the Main Class
public class Library {

    // Main method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("********************Welcome to the UWU Library!********************");
        System.out.println("                  Select From The Following Options:               ");
        System.out.println("**********************************************************************");

        // Creating objects
        books ob = new books();
        students obStudent = new students();


        int choice;
        int searchChoice;

        do {

            ob.dispMenu();
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    book b = new book();
                    ob.addBook(b);
                    break;

                case 2:
                    ob.searchBySno();
                    break;

                case 3:
                    ob.showAllBooks();
                    break;

                case 4:
                    student s = new student();
                    obStudent.addStudent(s);
                    break;

                case 5:
                    obStudent.showAllStudents();
                    break;

                case 6:
                    obStudent.checkOutBook(ob);
                    break;

                case 7:
                    obStudent.checkInBook(ob);
                    break;
                case 8:
                    obStudent. showBorrowHistory();
                    break;


                case 0:
                    System.out.println("Thank You for Using UWU Library System!");
                    break;

                default:
                    System.out.println("ENTER BETWEEN 0 TO 8.");
            }

        } while (choice != 0);

        input.close();
    }
}
package College;
import java.util.Scanner;

public class Library {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("*********** Welcome to College Library Management System ***************");
        System.out.println("            Select From The Following Options: ");
        System.out.println(" ----> ");

        Books obj = new Books();
        Students obj1 = new Students();
        int choice;
        int searchChoice;

        do {
            obj.displayMenu();
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    Book b = new Book();
                    obj.addBook(b);
                    break;
                case 2:
                    obj.upgradeBookQty();
                    break;
                case 3:
                    System.out.println("Press 1 to search by Serial Number");
                    System.out.println("Press 2 to search by Author Name");
                    searchChoice = input.nextInt();

                    switch (searchChoice) {
                        case 1:
                            obj.searchBySno();
                            break;
                        case 2:
                            obj.searchByAuthorName();
                            break;
                        default:
                            System.out.println("Invalid Search Choice.");
                            break;
                    }
                    break;   // break case 3 (outer switch)

                case 4:
                    obj.displayAllBooks();
                    break;
                case 5:
                    Student s = new Student();
                    obj1.addStudent(s);
                    break;
                case 6:
                    obj1.showAllStudents();
                    break;
                case 7:
                    obj1.checkOutBook(obj);
                    break;
                case 8:
                    obj1.checkInBook(obj);
                    break;
                case 9:
                    System.out.println("Exiting Application...");
                    choice = 0; // to exit the loop
                    break;
                default:
                    System.out.println("Invalid Choice. Please try again.");
                    break;
            }

        } while (choice != 0);

        System.out.println("Thank you for using the College Library Management System. Goodbye!");
    }
}

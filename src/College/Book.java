package College;
import java.util.Scanner;
public class Book {
    int sNo;
    String bookName;
    String authorName;
    int price;
    int bookQty;
    int bookQtyCopy;

    Scanner input= new Scanner(System.in);
    public Book(){
        System.out.println("Enter Book Serial Number: ");
        this.sNo = input.nextInt();
        input.nextLine();
        System.out.println("Enter Book Name: ");
        this.bookName = input.nextLine();
        System.out.println("Enter Author Name: ");
        this.authorName = input.nextLine();
        System.out.println("Enter Book Price: ");
        this.price = input.nextInt();
        input.nextLine();
        System.out.println("Enter Book Quantity: ");
        this.bookQty = input.nextInt();
        bookQtyCopy = this.bookQty;

    }
}

package College;

import java.util.Scanner;

public class Books {
Book theBooks[] = new Book [100];
int count;
Scanner input = new Scanner(System.in);

public int compareBooks(Book b1 , Book b2){
    if(b1.bookName.equalsIgnoreCase(b2.bookName)){
 System.out.println("Book of this name already exists.");
 return 0;
    }
    if(b1.sNo == b2.sNo){
        System.out.println("Book of this serial No. already exist! ");
        return 0;
    }
    return 1;
}
//Adding the book

public void addBook(Book b){
    for( int i=0; i<count; i++){
        if(this.compareBooks(b, this.theBooks[i]) == 0)
            return;
    }
    if(count < 100){
        theBooks[count] = b;
        count++;
        System.out.println("Book added successfully");
    }else{
        System.out.println("No space to add more books");
    }
}
// Book search by serial number

public void searchBySno() {
    System.out.println("Enter Serial Number of Book ");
    int sNo = input.nextInt();

    int flag = 0;
    System.out.println("S.No\t\tName\t\tAuthor\t\tAvailable Qty\t\tTotal Qty");

    for (int i = 0; i < count; i++) {
        if (sNo == theBooks[i].sNo) {
            System.out.println(theBooks[i].sNo + "\t\t" + theBooks[i].bookName + "\t\t" + theBooks[i].authorName + "\t\t" + theBooks[i].bookQtyCopy + "\t\t" + theBooks[i].bookQty);
            flag++;
            return;
        }
    }
    if (flag == 0) {
        System.out.println("No Book found with this Serial Number" + sNo);
    }
}
//Search by author name
    public void searchByAuthorName() {
        System.out.println("Enter Author Name: ");
        String authorName = input.nextLine();
        int flag = 0;
        System.out.println("S.No\t\tName\t\tAuthor\t\tAvailable Qty\t\tTotal Qty");
        for (int i = 0; i < count; i++) {
            if (authorName.equalsIgnoreCase(theBooks[i].authorName)) {
                System.out.println(theBooks[i].sNo + "\t\t" + theBooks[i].bookName + "\t\t" + theBooks[i].authorName + "\t\t" + theBooks[i].bookQtyCopy + "\t\t" + theBooks[i].bookQty);
                flag++;
            }
        }
        if (flag == 0) {
            System.out.println("No Book found with this Author Name: " + authorName);
        }
    }
 // Display all books
 public void displayAllBooks(){
System.out.println("Showing all Books! ");
     System.out.println("S.No\t\tName\t\tAuthor\t\tAvailable Qty\t\tTotal Qty");
     for (int i = 0; i < count; i++) {
             System.out.println(theBooks[i].sNo + "\t\t" + theBooks[i].bookName + "\t\t" + theBooks[i].authorName + "\t\t" + theBooks[i].bookQtyCopy + "\t\t" + theBooks[i].bookQty);
         }
        }

 // updating book details
    public void upgradeBookQty(){
    System.out.println("Enter Serial Number of Book to update Quantity ");
    int sNo = input.nextInt();
    for(int i=0; i<count; i++){
        if(sNo == theBooks[i].sNo){
            System.out.println("Enter new Book Quqntity to be Added: ");
            int qty = input.nextInt();
            theBooks[i].bookQty += qty;
            theBooks[i].bookQtyCopy += qty;
            System.out.println("Book Quantity Updated Successfully");
            return;
        }
    }
    }

    // create display menu function

    public void displayMenu(){
        System.out.println("Press 1  to Add new Book. ");
        System.out.println("Press 2 to Update Book Quantity. ");
        System.out.println("Press 3 to search a Book. ");
        System.out.println("Press 4 to Display all Books. ");
        System.out.println("Press 5 to register a student. ");
        System.out.println("Press 6 to show all Registered Students. ");
        System.out.println("press 7 to Check Out Book. ");
        System.out.println("Press 8 to Check In Book. ");
        System.out.println("Press 9 to Exit Application. ");
    }

    // to search available books the library
    public int isAvailable(int sNo) {
        for (int i = 0; i < count; i++) {
            if (sNo == theBooks[i].sNo) {
                if (theBooks[i].bookQtyCopy > 0) {
                    System.out.println("Book is available. ");
                    return i;
                } else {
                    System.out.println("Book is not available. ");
                    return -1;
                }
            }
        }
            System.out.println("No Book found with this Serial Number" + sNo + "is available in Library.");
            return -1;
        }

        // to remove book from library when checked out
        public Book checkOutBook(){
            System.out.println("Enter Serial Number of Book to be Checked Out: ");
            int sNo = input.nextInt();
            int bookIndex = isAvailable(sNo);
            if(bookIndex != -1){
                theBooks[bookIndex].bookQtyCopy--;
                System.out.println("Book Checked Out Successfully.");
                return theBooks[bookIndex];
            }
            return null;
        }

        // to add book back to library when returned
    public void checkInBook(Book b){
    for(int i=0; i<count; i++){
        if(b.equals(theBooks[i])){
            theBooks[i].bookQtyCopy++;
            System.out.println("Book Returned Successfully.");
            return;
        }
    }
    }
    }



package College;
import java.util.Scanner;

public class Students {
    Scanner input = new Scanner(System.in);
    Student theStudents[] = new Student[60];
    int count = 0;

    public void addStudent(Student s) {
        for (int i = 0; i < count; i++) {
            if (s.regNum.equalsIgnoreCase(theStudents[i].regNum)) {
                System.out.println("Student with registration number: " + s.regNum + " already exists.");
                return;
            }
        }

        if (count < 60) {
            theStudents[count] = s;
            count++;
            System.out.println("Student added successfully.");
        }
    }

    // Display all the students

    public void showAllStudents(){
        System.out.println("Student Name\t\tReg Number");
        for(int i=0; i<count; i++){
            System.out.println(theStudents[i].studentName + "\t\t" + theStudents[i].regNum);
        }
    }

    // check if student exists by reg number
    public int isStudent(){
        System.out.println("Enter Registration Number: ");
        String regNum = input.nextLine();
        for(int i=0; i<count; i++){
            if(regNum.equalsIgnoreCase(theStudents[i].regNum)){
                return i;
            }
        }
        System.out.println("Student is not registered.");
        System.out.println("Register student first.");
        return -1;
    }

    // to remove the book from the issued book array of student
    public void checkOutBook(Books book){
        int studentIndex = this.isStudent();
        if(studentIndex != -1){
            System.out.println("checking out book for student ");

            book.displayAllBooks();
            Book b = book.checkOutBook();
            System.out.println("Book checked out successfully.");
            if( b != null){
                if (theStudents[studentIndex].booksCount <=3){
                    System.out.println("adding book to student issued book ");
                    theStudents[studentIndex].issuedBooks[theStudents[studentIndex].booksCount] = b;
                    theStudents[studentIndex].booksCount++;
                    return;
                }else{
                    System.out.println("Student Can't issue more than 3 books.");
                    return;
                }
            }
            System.out.println("Book is not available.");
        }
    }

    // to add the book to the issued book array of student
    public void checkInBook(Books book){
        int studentIndex = this.isStudent();
        if(studentIndex != -1){
            System.out.println("S.No\t\tBook Name\t\tAuthor Name");
            Student s= theStudents[studentIndex];

            for(int i=0; i<s.booksCount; i++){
                System.out.println(s.issuedBooks[i].sNo+ "\t\t\t"+s.issuedBooks[i].bookName+ "\t\t\t"+s.issuedBooks[i].authorName);
            }
            System.out.println("Enter Serial Number of Book to be checked in: ");
            int sNo = input.nextInt();
            for(int i=0; i<s.booksCount; i++){
                if(sNo == s.issuedBooks[i].sNo){
                    book.checkInBook(s.issuedBooks[i]);
                    // remove book from issued book array
                    for(int j=i; j<s.booksCount-1; j++){
                        s.issuedBooks[j] = s.issuedBooks[j+1];
                    }
                    s.issuedBooks[s.booksCount-1] = null;
                    s.booksCount--;
                    System.out.println("Book checked in successfully.");
                    return;
                }
            }
            System.out.println("Book of Serial Number: "+ sNo + " not Found." );
        }
    }
}

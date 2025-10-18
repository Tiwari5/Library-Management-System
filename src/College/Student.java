package College;

import java.util.Scanner;

public class Student {
    String studentName;
    String regNum;
 // for number of book each student can issue
    Book issuedBooks[] = new Book[3];
    int booksCount =0;
    Scanner input = new Scanner (System.in);

    public Student(){
        System.out.println("Enter Student Name: ");
        this.studentName = input.nextLine();
        System.out.println("Enter Registration Number: ");
        this.regNum = input.nextLine();
    }
}

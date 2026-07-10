package importstatment;

import java.util.Scanner;

public class liberyManagmentSystem {
	public static void main(String[] args) {
    System.out.println("hii print which resource you are using");
    Scanner sc = new Scanner(System.in);
    String Stream = sc.nextLine();

    // Use .equals() for string comparison
    if (Stream.equals("Magzine")) {
        liberyItem l = new Magzine("title", 101);
        Magzine lm = (Magzine) l;
        lm.display();
    }
    else if (Stream.equals("book")) {
        liberyItem l = new Book("title", 1230);
        Book lb = (Book) l;
        lb.display();
    }
    else {
        // Note: This 'else' will catch anything that isn't 'Magzine' or 'book'
        liberyItem l = new digitalResource("gvpce", 234);
        digitalResource ld = (digitalResource) l;
        ld.display();
    }
}}

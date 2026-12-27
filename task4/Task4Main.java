package task4;

import java.util.Scanner;

public class Task4Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Book firstBook = new Book();
        firstBook.showHeading("Book 1: created with the non-parameterized constructor");
        firstBook.accept(sc);
        firstBook.showHeading("Book 1 details:");
        firstBook.show();

        Book secondBook = new Book("Let Us Java", "Yashavant Kanetkar");
        secondBook.showHeading("Book 2: created with the constructor that takes title and author");
        secondBook.showHeading("Book 2 details:");
        secondBook.show();

        Book thirdBook = new Book("Effective Java", "Joshua Bloch", 3500.00);
        thirdBook.showHeading("Book 3: created with the constructor that takes title, author and price");
        thirdBook.showHeading("Book 3 details:");
        thirdBook.show();

        thirdBook.showTitle("Reading one property with a getter: ");

        sc.close();
    }
}

package task6;

import java.util.Scanner;

public class Task6Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Book firstBook = new Book();
        firstBook.showHeading("Book 1: created with the non-parameterized constructor");
        firstBook.accept(sc);
        firstBook.showHeading("Book 1 details:");
        firstBook.show();

        Book secondBook = new Book("Let Us Java", "Yashavant Kanetkar", 425.00);
        secondBook.showHeading("Book 2: created with the parameterized constructor");
        secondBook.showHeading("Book 2 details:");
        secondBook.show();

        secondBook.setPrice(399.00);
        secondBook.showHeading("Book 2 after setPrice(399.00):");
        secondBook.show();

        secondBook.showAuthor("Reading one property with a getter: ");

        sc.close();
    }
}

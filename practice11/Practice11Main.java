package practice11;

import java.util.Scanner;

public class Practice11Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        UpperCase firstString = new UpperCase();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showUpper("String 1 in upper case: ");

        UpperCase secondString = new UpperCase("Orange is a Fruit");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showUpper("String 2 in upper case: ");

        UpperCase emptyString = new UpperCase();
        emptyString.showHeading("String 3: empty string");
        emptyString.showUpper("String 3 in upper case: ");

        sc.close();
    }
}

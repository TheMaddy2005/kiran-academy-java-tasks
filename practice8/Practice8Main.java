package practice8;

import java.util.Scanner;

public class Practice8Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ReverseString firstString = new ReverseString();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showReverse("String 1 in reverse: ");

        ReverseString secondString = new ReverseString("Radha");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showReverse("String 2 in reverse: ");

        ReverseString emptyString = new ReverseString();
        emptyString.showHeading("String 3: empty string");
        emptyString.showReverse("String 3 in reverse: ");

        sc.close();
    }
}

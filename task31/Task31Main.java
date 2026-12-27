package task31;

import java.util.Scanner;

public class Task31Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ReverseEachWord firstString = new ReverseEachWord();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showReversedWords("String 1 with each word reversed: ");

        ReverseEachWord secondString = new ReverseEachWord("Java is easy");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showReversedWords("String 2 with each word reversed: ");

        ReverseEachWord spacedString = new ReverseEachWord("Java  is   easy");
        spacedString.showHeading("String 3: a sentence with more than one space");
        spacedString.show();
        spacedString.showReversedWords("String 3 with each word reversed: ");

        ReverseEachWord emptyString = new ReverseEachWord();
        emptyString.showHeading("String 4: empty string");
        emptyString.showReversedWords("String 4 with each word reversed: ");

        sc.close();
    }
}

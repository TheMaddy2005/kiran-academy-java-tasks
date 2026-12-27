package task29;

import java.util.Scanner;

public class Task29Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ReverseSentence firstString = new ReverseSentence();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showReversedSentence("String 1 with the words reversed: ");

        ReverseSentence secondString = new ReverseSentence("Java is easy");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showReversedSentence("String 2 with the words reversed: ");

        ReverseSentence spacedString = new ReverseSentence("Java  is   easy");
        spacedString.showHeading("String 3: a sentence with more than one space");
        spacedString.show();
        spacedString.showReversedSentence("String 3 with the words reversed: ");

        ReverseSentence emptyString = new ReverseSentence();
        emptyString.showHeading("String 4: empty string");
        emptyString.showReversedSentence("String 4 with the words reversed: ");

        sc.close();
    }
}

package task36;

import java.util.Scanner;

public class Task36Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Pangram firstString = new Pangram();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showResult("String 1: ");

        Pangram secondString = new Pangram("The quick brown fox jumps over the lazy dog.");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showResult("String 2: ");

        Pangram thirdString = new Pangram("The quick brown fox jumps over the dog.");
        thirdString.showHeading("String 3: a sentence that is not a pangram");
        thirdString.show();
        thirdString.showResult("String 3: ");

        Pangram emptyString = new Pangram();
        emptyString.showHeading("String 4: empty string");
        emptyString.showResult("String 4: ");

        sc.close();
    }
}

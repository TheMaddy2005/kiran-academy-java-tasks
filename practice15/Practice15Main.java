package practice15;

import java.util.Scanner;

public class Practice15Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Anagram firstPair = new Anagram();
        firstPair.showHeading("Pair 1: created with the non-parameterized constructor");
        firstPair.accept(sc);
        firstPair.showHeading("Pair 1 details:");
        firstPair.show();
        firstPair.showResult("Pair 1: ");

        Anagram secondPair = new Anagram("The Morse Code", "Here come dots");
        secondPair.showHeading("Pair 2: created with the parameterized constructor");
        secondPair.showHeading("Pair 2 details:");
        secondPair.show();
        secondPair.showResult("Pair 2: ");

        Anagram thirdPair = new Anagram("Statue of Liberty", "Built to stay free");
        thirdPair.showHeading("Pair 3: created with the parameterized constructor");
        thirdPair.showHeading("Pair 3 details:");
        thirdPair.show();
        thirdPair.showResult("Pair 3: ");

        Anagram fourthPair = new Anagram("The Horse Code", "Here come dots");
        fourthPair.showHeading("Pair 4: the notes spelling, Horse instead of Morse");
        fourthPair.show();
        fourthPair.showResult("Pair 4: ");

        Anagram emptyPair = new Anagram();
        emptyPair.showHeading("Pair 5: empty strings");
        emptyPair.showResult("Pair 5: ");

        sc.close();
    }
}

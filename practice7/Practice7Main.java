package practice7;

import java.util.Scanner;

public class Practice7Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CountVowels firstString = new CountVowels();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showCount("String 1 vowel count: ");

        CountVowels secondString = new CountVowels("Java is a Object Oriented Programming Language!!!");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showCount("String 2 vowel count: ");

        CountVowels noVowelString = new CountVowels("Rhythm");
        noVowelString.showHeading("String 3: a string with no vowels");
        noVowelString.show();
        noVowelString.showCount("String 3 vowel count: ");

        CountVowels emptyString = new CountVowels();
        emptyString.showHeading("String 4: empty string");
        emptyString.showCount("String 4 vowel count: ");

        sc.close();
    }
}

package practice6;

import java.util.Scanner;

public class Practice6Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PrintVowels firstString = new PrintVowels();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showVowels("String 1 vowels: ");

        PrintVowels secondString = new PrintVowels("Radha");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showVowels("String 2 vowels: ");

        PrintVowels noVowelString = new PrintVowels("Rhythm");
        noVowelString.showHeading("String 3: a string with no vowels");
        noVowelString.show();
        noVowelString.showVowels("String 3 vowels: ");

        PrintVowels emptyString = new PrintVowels();
        emptyString.showHeading("String 4: empty string");
        emptyString.showVowels("String 4 vowels: ");

        sc.close();
    }
}

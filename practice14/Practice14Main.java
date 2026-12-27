package practice14;

import java.util.Scanner;

public class Practice14Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Palindrome firstString = new Palindrome();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showResult("String 1: ");

        Palindrome secondString = new Palindrome("level");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showResult("String 2: ");

        Palindrome thirdString = new Palindrome("Was it a car or a cat I saw?");
        thirdString.showHeading("String 3: a sentence");
        thirdString.show();
        thirdString.showResult("String 3: ");

        Palindrome fourthString = new Palindrome("Java");
        fourthString.showHeading("String 4: a word that is not a palindrome");
        fourthString.show();
        fourthString.showResult("String 4: ");

        Palindrome emptyString = new Palindrome();
        emptyString.showHeading("String 5: empty string");
        emptyString.showResult("String 5: ");

        sc.close();
    }
}

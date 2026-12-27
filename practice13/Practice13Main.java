package practice13;

import java.util.Scanner;

public class Practice13Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RemoveDigits firstString = new RemoveDigits();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showWithoutDigits("String 1 without digits: ");

        RemoveDigits secondString = new RemoveDigits("Java17isFun");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showWithoutDigits("String 2 without digits: ");

        RemoveDigits noDigitString = new RemoveDigits("NoDigitsHere");
        noDigitString.showHeading("String 3: a string with no digits");
        noDigitString.show();
        noDigitString.showWithoutDigits("String 3 without digits: ");

        RemoveDigits emptyString = new RemoveDigits();
        emptyString.showHeading("String 4: empty string");
        emptyString.showWithoutDigits("String 4 without digits: ");

        sc.close();
    }
}

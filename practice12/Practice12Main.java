package practice12;

import java.util.Scanner;

public class Practice12Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CountDigits firstString = new CountDigits();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showCount("String 1 digit count: ");

        CountDigits secondString = new CountDigits("Order 2026 has 12 items");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showCount("String 2 digit count: ");

        CountDigits noDigitString = new CountDigits("Was It a car or a cat I saw");
        noDigitString.showHeading("String 3: a string with no digits");
        noDigitString.show();
        noDigitString.showCount("String 3 digit count: ");

        CountDigits emptyString = new CountDigits();
        emptyString.showHeading("String 4: empty string");
        emptyString.showCount("String 4 digit count: ");

        sc.close();
    }
}

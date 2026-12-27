package task20;

import java.util.Scanner;

public class Task20Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RemoveSpecialSymbols firstString = new RemoveSpecialSymbols();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showWithoutSymbols("String 1 without special symbols: ");

        RemoveSpecialSymbols secondString = new RemoveSpecialSymbols("Was It a car, or a cat I saw?");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showWithoutSymbols("String 2 without special symbols: ");

        RemoveSpecialSymbols symbolString = new RemoveSpecialSymbols("abc@123#xyz!");
        symbolString.showHeading("String 3: a string with symbols and digits");
        symbolString.show();
        symbolString.showWithoutSymbols("String 3 without special symbols: ");

        RemoveSpecialSymbols emptyString = new RemoveSpecialSymbols();
        emptyString.showHeading("String 4: empty string");
        emptyString.showWithoutSymbols("String 4 without special symbols: ");

        sc.close();
    }
}

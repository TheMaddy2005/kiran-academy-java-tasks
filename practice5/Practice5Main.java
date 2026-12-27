package practice5;

import java.util.Scanner;

public class Practice5Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PrintString firstString = new PrintString();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showText("String 1 printed:");

        PrintString secondString = new PrintString("Kiran Academy Java");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showText("String 2 printed:");

        PrintString emptyString = new PrintString();
        emptyString.showHeading("String 3: empty string");
        emptyString.showText("String 3 printed:");

        sc.close();
    }
}

package practice9;

import java.util.Scanner;

public class Practice9Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CountSpaces firstString = new CountSpaces();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showCount("String 1 space count: ");

        CountSpaces secondString = new CountSpaces("Was It a car or a cat I saw");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showCount("String 2 space count: ");

        CountSpaces noSpaceString = new CountSpaces("NoSpacesHere");
        noSpaceString.showHeading("String 3: a string with no spaces");
        noSpaceString.show();
        noSpaceString.showCount("String 3 space count: ");

        CountSpaces emptyString = new CountSpaces();
        emptyString.showHeading("String 4: empty string");
        emptyString.showCount("String 4 space count: ");

        sc.close();
    }
}

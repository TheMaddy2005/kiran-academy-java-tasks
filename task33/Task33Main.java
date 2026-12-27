package task33;

import java.util.Scanner;

public class Task33Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RemoveSpaces firstString = new RemoveSpaces();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showWithoutSpaces("String 1 without spaces: ");

        RemoveSpaces secondString = new RemoveSpaces("Was It a car or a cat I saw");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showWithoutSpaces("String 2 without spaces: ");

        RemoveSpaces noSpaceString = new RemoveSpaces("NoSpacesHere");
        noSpaceString.showHeading("String 3: a string with no spaces");
        noSpaceString.show();
        noSpaceString.showWithoutSpaces("String 3 without spaces: ");

        RemoveSpaces emptyString = new RemoveSpaces();
        emptyString.showHeading("String 4: empty string");
        emptyString.showWithoutSpaces("String 4 without spaces: ");

        sc.close();
    }
}

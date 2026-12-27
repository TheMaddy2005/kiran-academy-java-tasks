package practice10;

import java.util.Scanner;

public class Practice10Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LowerCase firstString = new LowerCase();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showLower("String 1 in lower case: ");

        LowerCase secondString = new LowerCase("ORANGE is A Fruit or a Color");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showLower("String 2 in lower case: ");

        LowerCase emptyString = new LowerCase();
        emptyString.showHeading("String 3: empty string");
        emptyString.showLower("String 3 in lower case: ");

        sc.close();
    }
}

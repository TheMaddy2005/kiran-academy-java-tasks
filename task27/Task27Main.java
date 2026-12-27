package task27;

import java.util.Scanner;

public class Task27Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TitleCase firstString = new TitleCase();
        firstString.showHeading("String 1: created with the non-parameterized constructor");
        firstString.accept(sc);
        firstString.showHeading("String 1 details:");
        firstString.show();
        firstString.showTitle("String 1 in title case: ");

        TitleCase secondString = new TitleCase("ORANGE is A Fruit or a Color");
        secondString.showHeading("String 2: created with the parameterized constructor");
        secondString.showHeading("String 2 details:");
        secondString.show();
        secondString.showTitle("String 2 in title case: ");

        TitleCase emptyString = new TitleCase();
        emptyString.showHeading("String 3: empty string");
        emptyString.showTitle("String 3 in title case: ");

        sc.close();
    }
}

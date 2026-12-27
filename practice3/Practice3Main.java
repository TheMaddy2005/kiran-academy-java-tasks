package practice3;

import java.util.Scanner;

public class Practice3Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LeftToRight firstArray = new LeftToRight();
        firstArray.showHeading("Array 1: created with the non-parameterized constructor");
        firstArray.accept(sc);
        firstArray.showHeading("Array 1 details:");
        firstArray.show();
        firstArray.showLeftToRight("Array 1 printed from left to right:");

        LeftToRight secondArray = new LeftToRight(new int[] {5, 4, 6, 3, 2, 0, 1});
        secondArray.showHeading("Array 2: created with the parameterized constructor");
        secondArray.showHeading("Array 2 details:");
        secondArray.show();
        secondArray.showLeftToRight("Array 2 printed from left to right:");

        LeftToRight emptyArray = new LeftToRight();
        emptyArray.showHeading("Array 3: empty array");
        emptyArray.showLeftToRight("Array 3 printed from left to right:");

        sc.close();
    }
}

package task16;

import java.util.Scanner;

public class Task16Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        FromPosition firstArray = new FromPosition();
        firstArray.showHeading("Array 1: created with the non-parameterized constructor");
        firstArray.accept(sc);
        firstArray.showHeading("Array 1 details:");
        firstArray.show();
        firstArray.showFromPosition(3, "Array 1 printed from the 3rd position:");

        FromPosition secondArray = new FromPosition(new int[] {0, 1, 2, 3, 4, 5, 6});
        secondArray.showHeading("Array 2: created with the parameterized constructor");
        secondArray.showHeading("Array 2 details:");
        secondArray.show();
        secondArray.showFromPosition(5, "Array 2 printed from the 5th position:");
        secondArray.showFromPosition(1, "Array 2 printed from the 1st position:");
        secondArray.showFromPosition(9, "Array 2 printed from the 9th position:");

        FromPosition emptyArray = new FromPosition();
        emptyArray.showHeading("Array 3: empty array");
        emptyArray.showFromPosition(2, "Array 3 printed from the 2nd position:");

        sc.close();
    }
}

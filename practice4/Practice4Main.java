package practice4;

import java.util.Scanner;

public class Practice4Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RightToLeft firstArray = new RightToLeft();
        firstArray.showHeading("Array 1: created with the non-parameterized constructor");
        firstArray.accept(sc);
        firstArray.showHeading("Array 1 details:");
        firstArray.show();
        firstArray.showRightToLeft("Array 1 printed from right to left:");

        RightToLeft secondArray = new RightToLeft(new int[] {5, 4, 6, 3, 2, 0, 1});
        secondArray.showHeading("Array 2: created with the parameterized constructor");
        secondArray.showHeading("Array 2 details:");
        secondArray.show();
        secondArray.showRightToLeft("Array 2 printed from right to left:");

        RightToLeft emptyArray = new RightToLeft();
        emptyArray.showHeading("Array 3: empty array");
        emptyArray.showRightToLeft("Array 3 printed from right to left:");

        sc.close();
    }
}

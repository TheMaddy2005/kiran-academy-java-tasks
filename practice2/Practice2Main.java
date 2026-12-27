package practice2;

import java.util.Scanner;

public class Practice2Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayCopy firstArray = new ArrayCopy();
        firstArray.showHeading("Array 1: created with the non-parameterized constructor");
        firstArray.accept(sc);
        firstArray.showHeading("Array 1 details:");
        firstArray.show();
        firstArray.showCopy("Array 1 copied into another array:");

        ArrayCopy secondArray = new ArrayCopy(new int[] {5, 4, 6, 3, 2, 0, 1});
        secondArray.showHeading("Array 2: created with the parameterized constructor");
        secondArray.showHeading("Array 2 details:");
        secondArray.show();
        secondArray.showCopy("Array 2 copied into another array:");

        ArrayCopy emptyArray = new ArrayCopy();
        emptyArray.showHeading("Array 3: empty array");
        emptyArray.showCopy("Array 3 copied into another array:");

        sc.close();
    }
}

package task11;

import java.util.Scanner;

public class Task11Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArraySum firstArray = new ArraySum();
        firstArray.showHeading("Array 1: created with the non-parameterized constructor");
        firstArray.accept(sc);
        firstArray.showHeading("Array 1 details:");
        firstArray.show();
        firstArray.showSum("Sum of array 1 elements: ");

        ArraySum secondArray = new ArraySum(new int[] {5, 15, 25, 40});
        secondArray.showHeading("Array 2: created with the parameterized constructor");
        secondArray.showHeading("Array 2 details:");
        secondArray.show();
        secondArray.showSum("Sum of array 2 elements: ");

        ArraySum emptyArray = new ArraySum();
        emptyArray.showHeading("Array 3: empty array");
        emptyArray.showSum("Sum of array 3 elements: ");

        sc.close();
    }
}

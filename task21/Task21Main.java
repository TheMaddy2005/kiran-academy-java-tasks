package task21;

import java.util.Scanner;

public class Task21Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayReverse firstArray = new ArrayReverse();
        firstArray.showHeading("Array 1: created with the non-parameterized constructor");
        firstArray.accept(sc);
        firstArray.showHeading("Array 1 before reverse:");
        firstArray.show();
        firstArray.reverse();
        firstArray.showHeading("Array 1 after reverse:");
        firstArray.show();

        ArrayReverse secondArray = new ArrayReverse(new int[] {4, 5, 6, 7, 0, 1, 2, 3});
        secondArray.showHeading("Array 2: created with the parameterized constructor");
        secondArray.showHeading("Array 2 before reverse:");
        secondArray.show();
        secondArray.reverse();
        secondArray.showHeading("Array 2 after reverse:");
        secondArray.show();

        ArrayReverse emptyArray = new ArrayReverse();
        emptyArray.showHeading("Array 3: empty array before reverse:");
        emptyArray.show();
        emptyArray.reverse();
        emptyArray.showHeading("Array 3: empty array after reverse:");
        emptyArray.show();

        sc.close();
    }
}

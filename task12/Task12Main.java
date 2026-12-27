package task12;

import java.util.Scanner;

public class Task12Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SecondLargest firstArray = new SecondLargest();
        firstArray.showHeading("Array 1: created with the non-parameterized constructor");
        firstArray.accept(sc);
        firstArray.showHeading("Array 1 details:");
        firstArray.show();
        firstArray.showSecondLargest();

        SecondLargest secondArray = new SecondLargest(new int[] {45, 12, 45, 88, 3});
        secondArray.showHeading("Array 2: created with the parameterized constructor");
        secondArray.showHeading("Array 2 details:");
        secondArray.show();
        secondArray.showSecondLargest();

        SecondLargest duplicateArray = new SecondLargest(new int[] {7, 7});
        duplicateArray.showHeading("Array 3: only one distinct number");
        duplicateArray.show();
        duplicateArray.showSecondLargest();

        SecondLargest emptyArray = new SecondLargest();
        emptyArray.showHeading("Array 4: empty array");
        emptyArray.show();
        emptyArray.showSecondLargest();

        sc.close();
    }
}

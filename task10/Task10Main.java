package task10;

import java.util.Scanner;

public class Task10Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SecondSmallest firstArray = new SecondSmallest();
        firstArray.showHeading("Array 1: created with the non-parameterized constructor");
        firstArray.accept(sc);
        firstArray.showHeading("Array 1 details:");
        firstArray.show();
        firstArray.showSecondSmallest();

        SecondSmallest secondArray = new SecondSmallest(new int[] {45, 12, 45, 88, 3});
        secondArray.showHeading("Array 2: created with the parameterized constructor");
        secondArray.showHeading("Array 2 details:");
        secondArray.show();
        secondArray.showSecondSmallest();

        SecondSmallest duplicateArray = new SecondSmallest(new int[] {7, 7});
        duplicateArray.showHeading("Array 3: only one distinct number");
        duplicateArray.show();
        duplicateArray.showSecondSmallest();

        SecondSmallest emptyArray = new SecondSmallest();
        emptyArray.showHeading("Array 4: empty array");
        emptyArray.show();
        emptyArray.showSecondSmallest();

        sc.close();
    }
}

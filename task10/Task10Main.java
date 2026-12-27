package task10;

import java.util.Scanner;

public class Task10Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        NumberArray firstArray = new NumberArray();
        firstArray.showHeading("Array 1: created with the non-parameterized constructor");
        firstArray.accept(sc);
        firstArray.showHeading("Array 1 details:");
        firstArray.show();
        firstArray.showHeading("Array 1 numbers divisible by 3 and 5:");
        firstArray.showDivisibleByThreeAndFive();

        NumberArray secondArray = new NumberArray(new int[] {15, 9, 10, 30, 45, 7, 60});
        secondArray.showHeading("Array 2: created with the parameterized constructor");
        secondArray.showHeading("Array 2 details:");
        secondArray.show();
        secondArray.showHeading("Array 2 numbers divisible by 3 and 5:");
        secondArray.showDivisibleByThreeAndFive();

        NumberArray emptyArray = new NumberArray();
        emptyArray.showHeading("Array 3: empty array");
        emptyArray.showDivisibleByThreeAndFive();

        sc.close();
    }
}

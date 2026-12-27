package practice1;

import java.util.Scanner;

public class Practice1Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        EvenOddCount firstArray = new EvenOddCount();
        firstArray.showHeading("Array 1: created with the non-parameterized constructor");
        firstArray.accept(sc);
        firstArray.showHeading("Array 1 details:");
        firstArray.show();
        firstArray.showCounts("Array 1 even and odd count:");

        EvenOddCount secondArray = new EvenOddCount(new int[] {12, 7, 8, 15, 20, 33});
        secondArray.showHeading("Array 2: created with the parameterized constructor");
        secondArray.showHeading("Array 2 details:");
        secondArray.show();
        secondArray.showCounts("Array 2 even and odd count:");

        EvenOddCount emptyArray = new EvenOddCount();
        emptyArray.showHeading("Array 3: empty array");
        emptyArray.showCounts("Array 3 even and odd count:");

        sc.close();
    }
}

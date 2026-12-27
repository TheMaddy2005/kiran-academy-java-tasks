package task22;

import java.util.Scanner;

public class Task22Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MatrixMultiply firstPair = new MatrixMultiply();
        firstPair.showHeading("Matrices 1: created with the non-parameterized constructor");
        firstPair.accept(sc);
        firstPair.showHeading("Matrices 1 details:");
        firstPair.showFirst();
        firstPair.showSecond();
        firstPair.showProduct();

        MatrixMultiply secondPair = new MatrixMultiply(new int[][] {{1, 2, 3}, {4, 5, 6}}, new int[][] {{7, 8}, {9, 10}, {11, 12}});
        secondPair.showHeading("Matrices 2: created with the parameterized constructor");
        secondPair.showHeading("Matrices 2 details:");
        secondPair.showFirst();
        secondPair.showSecond();
        secondPair.showProduct();

        MatrixMultiply thirdPair = new MatrixMultiply(new int[][] {{1, 2, 3}, {4, 5, 6}}, new int[][] {{7, 8}, {9, 10}});
        thirdPair.showHeading("Matrices 3: sizes that do not match");
        thirdPair.showFirst();
        thirdPair.showSecond();
        thirdPair.showProduct();

        MatrixMultiply emptyPair = new MatrixMultiply();
        emptyPair.showHeading("Matrices 4: empty matrices");
        emptyPair.showProduct();

        sc.close();
    }
}

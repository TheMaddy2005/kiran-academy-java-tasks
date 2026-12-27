package task19;

import java.util.Scanner;

public class MatrixMultiply {

    private int[][] firstMatrix;
    private int[][] secondMatrix;

    public MatrixMultiply() {
        firstMatrix = new int[0][0];
        secondMatrix = new int[0][0];
    }

    public MatrixMultiply(int[][] firstMatrix, int[][] secondMatrix) {
        this.firstMatrix = firstMatrix;
        this.secondMatrix = secondMatrix;
    }

    public int[][] getFirstMatrix() {
        return firstMatrix;
    }

    public void setFirstMatrix(int[][] firstMatrix) {
        this.firstMatrix = firstMatrix;
    }

    public int[][] getSecondMatrix() {
        return secondMatrix;
    }

    public void setSecondMatrix(int[][] secondMatrix) {
        this.secondMatrix = secondMatrix;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter rows of matrix A: ");
        int rowsOfFirst = sc.nextInt();
        System.out.print("Enter columns of matrix A: ");
        int columnsOfFirst = sc.nextInt();
        firstMatrix = new int[rowsOfFirst][columnsOfFirst];
        for (int i = 0; i < rowsOfFirst; i++) {
            for (int j = 0; j < columnsOfFirst; j++) {
                System.out.print("Enter A[" + i + "][" + j + "]: ");
                firstMatrix[i][j] = sc.nextInt();
            }
        }
        System.out.print("Enter rows of matrix B: ");
        int rowsOfSecond = sc.nextInt();
        System.out.print("Enter columns of matrix B: ");
        int columnsOfSecond = sc.nextInt();
        secondMatrix = new int[rowsOfSecond][columnsOfSecond];
        for (int i = 0; i < rowsOfSecond; i++) {
            for (int j = 0; j < columnsOfSecond; j++) {
                System.out.print("Enter B[" + i + "][" + j + "]: ");
                secondMatrix[i][j] = sc.nextInt();
            }
        }
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void showFirst() {
        showMatrix("Matrix A:", firstMatrix);
    }

    public void showSecond() {
        showMatrix("Matrix B:", secondMatrix);
    }

    public void showProduct() {
        int[][] product = multiply();
        if (product == null) {
            System.out.println("These matrices cannot be multiplied: both matrices must be non-empty and columns of A must equal rows of B.");
            System.out.println();
        } else {
            showMatrix("Product A x B:", product);
        }
    }

    public int[][] multiply() {
        if (firstMatrix == null || secondMatrix == null) {
            return null;
        }
        if (firstMatrix.length == 0 || secondMatrix.length == 0) {
            return null;
        }
        int innerSize = firstMatrix[0].length;
        if (secondMatrix.length != innerSize) {
            return null;
        }
        int rows = firstMatrix.length;
        int columns = secondMatrix[0].length;
        int[][] product = new int[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                int total = 0;
                for (int k = 0; k < innerSize; k++) {
                    total = total + firstMatrix[i][k] * secondMatrix[k][j];
                }
                product[i][j] = total;
            }
        }
        return product;
    }

    private void showMatrix(String heading, int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            System.out.println(heading + " none");
            System.out.println();
            return;
        }
        System.out.println(heading);
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}

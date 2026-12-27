package practice2;

import java.util.Scanner;

public class ArrayCopy {

    private int[] numbers;

    public ArrayCopy() {
        numbers = new int[0];
    }

    public ArrayCopy(int[] numbers) {
        this.numbers = numbers;
    }

    public int[] getNumbers() {
        return numbers;
    }

    public void setNumbers(int[] numbers) {
        this.numbers = numbers;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter how many numbers: ");
        int size = sc.nextInt();
        numbers = new int[size];
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.print("Numbers: ");
        if (numbers == null || numbers.length == 0) {
            System.out.print("none");
        } else {
            for (int i = 0; i < numbers.length; i++) {
                System.out.print(numbers[i] + " ");
            }
        }
        System.out.println();
        System.out.println();
    }

    public int[] copyArray() {
        if (numbers == null) {
            return new int[0];
        }
        int[] copy = new int[numbers.length];
        int k = 0;
        while (k < numbers.length) {
            copy[k] = numbers[k];
            k++;
        }
        return copy;
    }

    public void showCopy(String heading) {
        System.out.println(heading);
        int[] copy = copyArray();
        System.out.print("Original : ");
        showValues(numbers);
        System.out.print("Copy     : ");
        showValues(copy);
        System.out.println("Same array object: " + (copy == numbers));
        System.out.println();
    }

    private void showValues(int[] values) {
        if (values == null || values.length == 0) {
            System.out.print("none");
        } else {
            for (int i = 0; i < values.length; i++) {
                System.out.print(values[i] + " ");
            }
        }
        System.out.println();
    }
}

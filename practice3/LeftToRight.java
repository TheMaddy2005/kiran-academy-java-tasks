package practice3;

import java.util.Scanner;

public class LeftToRight {

    private int[] numbers;

    public LeftToRight() {
        numbers = new int[0];
    }

    public LeftToRight(int[] numbers) {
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

    public void showLeftToRight(String heading) {
        System.out.println(heading);
        System.out.print("Array: ");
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
}

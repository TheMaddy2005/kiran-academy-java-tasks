package task19;

import java.util.Scanner;

public class FromPosition {

    private int[] numbers;

    public FromPosition() {
        numbers = new int[0];
    }

    public FromPosition(int[] numbers) {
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

    public void showFromPosition(int position, String heading) {
        System.out.println(heading);
        if (numbers == null || numbers.length == 0) {
            System.out.println("Array is empty.");
            System.out.println();
            return;
        }
        if (position < 1 || position > numbers.length) {
            System.out.println("Position " + position + " is out of range, enter 1 to " + numbers.length + ".");
            System.out.println();
            return;
        }
        System.out.print("Array: ");
        int start = position - 1;
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[(start + i) % numbers.length] + " ");
        }
        System.out.println();
        System.out.println();
    }
}

package practice4;

import java.util.Scanner;
import practice3.ArrayPrint;

public class RightToLeft {

    private int[] numbers;

    public RightToLeft() {
        numbers = new int[0];
    }

    public RightToLeft(int[] numbers) {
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
        ArrayPrint.printValues(numbers, false);
        System.out.println();
        System.out.println();
    }

    public void showRightToLeft(String heading) {
        System.out.println(heading);
        System.out.print("Array: ");
        ArrayPrint.printValues(numbers, true);
        System.out.println();
        System.out.println();
    }
}

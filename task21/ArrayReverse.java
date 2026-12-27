package task21;

import java.util.Scanner;

public class ArrayReverse {

    private int[] numbers;

    public ArrayReverse() {
        numbers = new int[0];
    }

    public ArrayReverse(int[] numbers) {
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

    public void reverse() {
        if (numbers == null) {
            return;
        }
        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            int temporary = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temporary;
            left++;
            right--;
        }
    }
}

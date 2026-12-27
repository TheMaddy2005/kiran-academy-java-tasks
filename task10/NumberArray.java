package task10;

import java.util.Scanner;

public class NumberArray {

    private int[] numbers;

    public NumberArray() {
        numbers = new int[0];
    }

    public NumberArray(int[] numbers) {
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

    public void showDivisibleByThreeAndFive() {
        System.out.print("Numbers divisible by 3 and 5: ");
        boolean found = false;
        if (numbers != null) {
            for (int i = 0; i < numbers.length; i++) {
                if (numbers[i] % 3 == 0 && numbers[i] % 5 == 0) {
                    System.out.print(numbers[i] + " ");
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.print("none");
        }
        System.out.println();
        System.out.println();
    }
}

package practice1;

import java.util.Scanner;

public class EvenOddCount {

    private int[] numbers;

    public EvenOddCount() {
        numbers = new int[0];
    }

    public EvenOddCount(int[] numbers) {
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

    public int countEven() {
        int count = 0;
        if (numbers != null) {
            for (int i = 0; i < numbers.length; i++) {
                if (numbers[i] % 2 == 0) {
                    count++;
                }
            }
        }
        return count;
    }

    public int countOdd() {
        int count = 0;
        if (numbers != null) {
            for (int i = 0; i < numbers.length; i++) {
                if (numbers[i] % 2 != 0) {
                    count++;
                }
            }
        }
        return count;
    }

    public void showCounts(String heading) {
        System.out.println(heading);
        System.out.println("Even elements : " + countEven());
        System.out.println("Odd elements  : " + countOdd());
        System.out.println();
    }
}

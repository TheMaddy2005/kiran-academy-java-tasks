package task12;

import java.util.Scanner;

public class SecondLargest {

    private int[] numbers;

    public SecondLargest() {
        numbers = new int[0];
    }

    public SecondLargest(int[] numbers) {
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

    public Integer findSecondLargest() {
        if (numbers == null || numbers.length < 2) {
            return null;
        }
        Integer largest = null;
        Integer secondLargest = null;
        for (int i = 0; i < numbers.length; i++) {
            int current = numbers[i];
            if (largest == null || current > largest) {
                secondLargest = largest;
                largest = current;
            } else if (current < largest && (secondLargest == null || current > secondLargest)) {
                secondLargest = current;
            }
        }
        return secondLargest;
    }

    public void showSecondLargest() {
        Integer secondLargest = findSecondLargest();
        if (secondLargest == null) {
            System.out.println("Second largest: none, need at least two distinct numbers.");
        } else {
            System.out.println("Second largest: " + secondLargest);
        }
        System.out.println();
    }
}

package task13;

import java.util.Scanner;

public class SecondSmallest {

    private int[] numbers;

    public SecondSmallest() {
        numbers = new int[0];
    }

    public SecondSmallest(int[] numbers) {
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

    public Integer findSecondSmallest() {
        if (numbers == null || numbers.length < 2) {
            return null;
        }
        Integer smallest = null;
        Integer secondSmallest = null;
        for (int i = 0; i < numbers.length; i++) {
            int current = numbers[i];
            if (smallest == null || current < smallest) {
                secondSmallest = smallest;
                smallest = current;
            } else if (current > smallest && (secondSmallest == null || current < secondSmallest)) {
                secondSmallest = current;
            }
        }
        return secondSmallest;
    }

    public void showSecondSmallest() {
        Integer secondSmallest = findSecondSmallest();
        if (secondSmallest == null) {
            System.out.println("Second smallest: none, need at least two distinct numbers.");
        } else {
            System.out.println("Second smallest: " + secondSmallest);
        }
        System.out.println();
    }
}

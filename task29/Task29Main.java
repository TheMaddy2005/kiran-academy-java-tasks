package task29;

import java.util.Scanner;

public class Task29Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee firstEmployee = new Employee();
        firstEmployee.showHeading("Employee 1: created with the non-parameterized constructor, which creates its own Phone");
        firstEmployee.accept(sc);
        firstEmployee.showHeading("Employee 1 details:");
        firstEmployee.show();

        Employee secondEmployee = new Employee(103, "Mandakini Manjal", new Phone("9876543210", "Realme"));
        secondEmployee.showHeading("Employee 2: created with the parameterized constructor and a Phone passed in");
        secondEmployee.showHeading("Employee 2 details:");
        secondEmployee.show();

        sc.close();
    }
}

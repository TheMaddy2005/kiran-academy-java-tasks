package task27;

import java.util.Scanner;

public class Task27Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee firstEmployee = new Employee();
        firstEmployee.showHeading("Employee 1: created with the non-parameterized constructor, which creates its own Laptop");
        firstEmployee.accept(sc);
        firstEmployee.showHeading("Employee 1 details:");
        firstEmployee.show();

        Employee secondEmployee = new Employee(102, "Mandakini Manjal", new Laptop("Dell", 16, 62000.00));
        secondEmployee.showHeading("Employee 2: created with the parameterized constructor and a Laptop passed in");
        secondEmployee.showHeading("Employee 2 details:");
        secondEmployee.show();

        sc.close();
    }
}

package task40;

import java.util.Scanner;

public class Task40Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee firstEmployee = new Employee();
        firstEmployee.showHeading("Employee 1: created with the non-parameterized constructor, which creates its own Login");
        firstEmployee.accept(sc);
        firstEmployee.showHeading("Employee 1 details:");
        firstEmployee.show();

        Employee secondEmployee = new Employee(101, "Mandakini Manjal", "Development",
                new Login("mandakini", "Java@123", "2026-12-27"));
        secondEmployee.showHeading("Employee 2: created with the parameterized constructor and a Login passed in");
        secondEmployee.showHeading("Employee 2 details:");
        secondEmployee.show();

        sc.close();
    }
}

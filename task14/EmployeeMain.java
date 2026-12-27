package task14;

import java.util.Scanner;

public class EmployeeMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee[] employees = Employee.createSampleEmployees();
        Employee.showHeading("5 employees:");
        Employee.showAll(employees);

        Employee.sortBySalaryLowToHigh(employees);
        Employee.showHeading("Sorted by salary, low to high:");
        Employee.showAll(employees);

        Employee.sortByAgeHighToLow(employees);
        Employee.showHeading("Sorted by age, high to low:");
        Employee.showAll(employees);

        sc.close();
    }
}

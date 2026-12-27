package task14;

import java.util.Scanner;

public class Employee {

    private String name;
    private int age;
    private double salary;

    public Employee() {
        name = "Not given";
        age = 0;
        salary = 0.0;
    }

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter employee name: ");
        setName(sc.nextLine());
        System.out.print("Enter employee age: ");
        setAge(sc.nextInt());
        System.out.print("Enter employee salary: ");
        setSalary(sc.nextDouble());
        sc.nextLine();
        System.out.println();
    }

    public static void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Employee name   : " + name);
        System.out.println("Employee age    : " + age);
        System.out.println("Employee salary : " + salary);
        System.out.println();
    }

    public static Employee[] createSampleEmployees() {
        Employee[] employees = new Employee[5];
        employees[0] = new Employee("Rohan Kulkarni", 24, 32000.00);
        employees[1] = new Employee("Sneha Patil", 22, 45000.00);
        employees[2] = new Employee("Amit Joshi", 29, 28000.00);
        employees[3] = new Employee("Priya Deshmukh", 26, 52000.00);
        employees[4] = new Employee("Karan Shinde", 23, 45000.00);
        return employees;
    }

    public static void sortBySalaryLowToHigh(Employee[] employees) {
        for (int i = 0; i < employees.length - 1; i++) {
            for (int j = 0; j < employees.length - 1 - i; j++) {
                if (employees[j].salary > employees[j + 1].salary) {
                    Employee temporary = employees[j];
                    employees[j] = employees[j + 1];
                    employees[j + 1] = temporary;
                }
            }
        }
    }

    public static void sortByAgeHighToLow(Employee[] employees) {
        for (int i = 0; i < employees.length - 1; i++) {
            for (int j = 0; j < employees.length - 1 - i; j++) {
                if (employees[j].age < employees[j + 1].age) {
                    Employee temporary = employees[j];
                    employees[j] = employees[j + 1];
                    employees[j + 1] = temporary;
                }
            }
        }
    }

    public static void showAll(Employee[] employees) {
        for (int i = 0; i < employees.length; i++) {
            System.out.println("Employee " + (i + 1) + ":");
            employees[i].show();
        }
    }
}

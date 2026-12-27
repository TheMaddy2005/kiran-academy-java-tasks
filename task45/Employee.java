package task45;

import java.util.Scanner;

public class Employee {

    private int employeeId;
    private String employeeName;
    private Laptop laptop;

    public Employee() {
        employeeId = 0;
        employeeName = "Not given";
        laptop = new Laptop();
    }

    public Employee(int employeeId, String employeeName, Laptop laptop) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.laptop = laptop;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Laptop getLaptop() {
        return laptop;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter employee id: ");
        setEmployeeId(sc.nextInt());
        sc.nextLine();
        System.out.print("Enter employee name: ");
        setEmployeeName(sc.nextLine());
        laptop.accept(sc);
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Employee id   : " + employeeId);
        System.out.println("Employee name : " + employeeName);
        System.out.println("Employee has a laptop:");
        laptop.show();
        System.out.println("toString()    : " + toString());
        System.out.println();
    }

    public String toString() {
        return "Employee[id=" + employeeId + ", name=" + employeeName + ", " + laptop.toString() + "]";
    }
}

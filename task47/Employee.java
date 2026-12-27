package task47;

import java.util.Scanner;

public class Employee {

    private int employeeId;
    private String employeeName;
    private Phone phone;

    public Employee() {
        this.employeeId = 0;
        this.employeeName = "Not given";
        this.phone = new Phone();
    }

    public Employee(int employeeId, String employeeName, Phone phone) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.phone = phone;
    }

    public int getEmployeeId() {
        return this.employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return this.employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Phone getPhone() {
        return this.phone;
    }

    public void setPhone(Phone phone) {
        this.phone = phone;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter employee id: ");
        this.setEmployeeId(sc.nextInt());
        sc.nextLine();
        System.out.print("Enter employee name: ");
        this.setEmployeeName(sc.nextLine());
        this.phone.accept(sc);
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Employee id   : " + this.employeeId);
        System.out.println("Employee name : " + this.employeeName);
        System.out.println("Employee has a phone:");
        this.phone.show();
        System.out.println("toString()    : " + this.toString());
        System.out.println();
    }

    public String toString() {
        return "Employee[id=" + this.employeeId + ", name=" + this.employeeName + ", " + this.phone.toString() + "]";
    }
}

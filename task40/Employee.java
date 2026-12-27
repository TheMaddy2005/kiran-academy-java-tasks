package task40;

import java.util.Scanner;

public class Employee {

    private int employeeId;
    private String employeeName;
    private String department;
    private Login login;

    public Employee() {
        employeeId = 0;
        employeeName = "Not given";
        department = "Not given";
        login = new Login();
    }

    public Employee(int employeeId, String employeeName, String department, Login login) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.login = login;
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Login getLogin() {
        return login;
    }

    public void setLogin(Login login) {
        this.login = login;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter employee id: ");
        setEmployeeId(sc.nextInt());
        sc.nextLine();
        System.out.print("Enter employee name: ");
        setEmployeeName(sc.nextLine());
        System.out.print("Enter department: ");
        setDepartment(sc.nextLine());
        login.accept(sc);
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Employee id   : " + employeeId);
        System.out.println("Employee name : " + employeeName);
        System.out.println("Department    : " + department);
        System.out.println("Employee has a login:");
        login.show();
        System.out.println("toString()    : " + toString());
        System.out.println();
    }

    public String toString() {
        return "Employee[id=" + employeeId + ", name=" + employeeName + ", department=" + department + ", "
                + login.toString() + "]";
    }
}

package task6;

import java.util.Scanner;

public class Student {

    private String name;
    private int rollNumber;
    private String course;

    public Student() {
        name = "Not given";
        rollNumber = 0;
        course = "Not given";
    }

    public Student(String name, int rollNumber, String course) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter student name: ");
        setName(sc.nextLine());
        System.out.print("Enter roll number: ");
        setRollNumber(sc.nextInt());
        sc.nextLine();
        System.out.print("Enter course: ");
        setCourse(sc.nextLine());
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Student name : " + name);
        System.out.println("Roll number  : " + rollNumber);
        System.out.println("Course       : " + course);
        System.out.println();
    }

    public void showName(String heading) {
        System.out.println(heading + "name = " + name);
    }
}

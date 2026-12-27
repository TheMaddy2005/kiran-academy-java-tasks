package task6;

import java.util.Scanner;

public class StudentMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student firstStudent = new Student();
        firstStudent.showHeading("Student 1: created with the non-parameterized constructor");
        firstStudent.accept(sc);
        firstStudent.showHeading("Student 1 details:");
        firstStudent.show();

        Student secondStudent = new Student("Mandakini Manjal", 42, "Java");
        secondStudent.showHeading("Student 2: created with the parameterized constructor");
        secondStudent.showHeading("Student 2 details:");
        secondStudent.show();

        secondStudent.setCourse("Core Java");
        secondStudent.showHeading("Student 2 after setCourse(Core Java):");
        secondStudent.show();

        secondStudent.showName("Reading one property with a getter: ");

        sc.close();
    }
}

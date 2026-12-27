package task2;

import java.util.Scanner;

public class Task2Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Car firstCar = new Car();
        firstCar.showHeading("Car 1: created with the non-parameterized constructor");
        firstCar.accept(sc);
        firstCar.showHeading("Car 1 details:");
        firstCar.show();

        Car secondCar = new Car("Hyundai i20", "White", 850000.00);
        secondCar.showHeading("Car 2: created with the parameterized constructor");
        secondCar.showHeading("Car 2 details:");
        secondCar.show();

        secondCar.setPrice(825000.00);
        secondCar.showHeading("Car 2 after setPrice(825000.00):");
        secondCar.show();

        secondCar.showColor("Reading one property with a getter: ");

        sc.close();
    }
}

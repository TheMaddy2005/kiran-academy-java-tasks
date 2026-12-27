package task45;

import java.util.Scanner;

public class Task45Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Car firstCar = new Car();
        firstCar.showHeading("Car 1: created with the non-parameterized constructor, which creates its own Fuel and Tyre");
        firstCar.accept(sc);
        firstCar.showHeading("Car 1 details:");
        firstCar.show();

        Car secondCar = new Car("MH12AB1234", "Tata Nexon", 1500000.00, new Petrol("Petrol", 106.50, 91),
                new Tyre("MRF", 16.0, "Tubeless"), 4);
        secondCar.showHeading("Car 2: created with the parameterized constructor, a Petrol and a Tyre passed in");
        secondCar.showHeading("Car 2 details:");
        secondCar.show();

        Bike firstBike = new Bike("MH12EF5678", "Honda Shine", 95000.00, new CNG("CNG", 76.00, 5.0),
                new Tyre("CEAT", 18.0, "Tubeless"), 125);
        firstBike.showHeading("Bike 1: created with the parameterized constructor, a CNG and a Tyre passed in");
        firstBike.showHeading("Bike 1 details:");
        firstBike.show();

        Truck firstTruck = new Truck("MH12GH9012", "Tata 407", 1200000.00, new Diesel("Diesel", 94.20, "Kiran Pump"),
                new Tyre("Apollo", 20.0, "Tube"), 2.5);
        firstTruck.showHeading("Truck 1: created with the parameterized constructor, a Diesel and a Tyre passed in");
        firstTruck.showHeading("Truck 1 details:");
        firstTruck.show();

        AutoRikshaw firstAutoRikshaw = new AutoRikshaw("MH12JK3456", "Bajaj RE", 250000.00,
                new CNG("CNG", 76.00, 3.0), new Tyre("MRF", 12.0, "Tubeless"), 3);
        firstAutoRikshaw.showHeading("AutoRikshaw 1: created with the parameterized constructor, a CNG and a Tyre passed in");
        firstAutoRikshaw.showHeading("AutoRikshaw 1 details:");
        firstAutoRikshaw.show();

        sc.close();
    }
}

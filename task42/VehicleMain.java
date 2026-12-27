package task42;

import java.util.Scanner;

public class VehicleMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ElectricCar firstElectricCar = new ElectricCar();
        firstElectricCar.showHeading("ElectricCar 1: created with the non-parameterized constructor");
        firstElectricCar.accept(sc);
        firstElectricCar.showHeading("ElectricCar 1 details:");
        firstElectricCar.show();

        Car firstCar = new Car("MH12CD4321", "Hyundai i20", 850000.00, 4, "Petrol");
        firstCar.showHeading("Car 1: created with the parameterized constructor");
        firstCar.showHeading("Car 1 details:");
        firstCar.show();

        Bike firstBike = new Bike("MH12EF5678", "Honda Shine", 95000.00, 125);
        firstBike.showHeading("Bike 1: created with the parameterized constructor");
        firstBike.showHeading("Bike 1 details:");
        firstBike.show();

        Truck firstTruck = new Truck("MH12GH9012", "Tata 407", 1200000.00, 2.5);
        firstTruck.showHeading("Truck 1: created with the parameterized constructor");
        firstTruck.showHeading("Truck 1 details:");
        firstTruck.show();

        AutoRikshaw firstAutoRikshaw = new AutoRikshaw("MH12JK3456", "Bajaj RE", 250000.00, 3);
        firstAutoRikshaw.showHeading("AutoRikshaw 1: created with the parameterized constructor");
        firstAutoRikshaw.showHeading("AutoRikshaw 1 details:");
        firstAutoRikshaw.show();

        ElectricBike firstElectricBike = new ElectricBike("MH12LM7890", "Ola S1", 130000.00, 0, 4.0, 130.0);
        firstElectricBike.showHeading("ElectricBike 1: created with the parameterized constructor");
        firstElectricBike.showHeading("ElectricBike 1 details:");
        firstElectricBike.show();

        ElectricAutoRikshaw firstElectricAuto = new ElectricAutoRikshaw("MH12NP2345", "Mahindra Treo", 320000.00, 3, 7.4, 130.0);
        firstElectricAuto.showHeading("ElectricAutoRikshaw 1: created with the parameterized constructor");
        firstElectricAuto.showHeading("ElectricAutoRikshaw 1 details:");
        firstElectricAuto.show();

        sc.close();
    }
}

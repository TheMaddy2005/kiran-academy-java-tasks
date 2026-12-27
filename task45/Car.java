package task45;

import java.util.Scanner;

public class Car extends Vehicle {

    private int numberOfDoors;

    public Car() {
        super();
        this.numberOfDoors = 0;
    }

    public Car(String vehicleNumber, String brand, double price, Fuel fuel, Tyre tyre, int numberOfDoors) {
        super(vehicleNumber, brand, price, fuel, tyre);
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() {
        return this.numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter number of doors: ");
        this.setNumberOfDoors(sc.nextInt());
        sc.nextLine();
        System.out.println();
    }

    public void show() {
        super.show();
        System.out.println("Number of doors: " + this.numberOfDoors);
        System.out.println("toString()     : " + this.toString());
        System.out.println();
    }

    public String toString() {
        return "Car[number=" + getVehicleNumber() + ", brand=" + getBrand() + ", price=" + getPrice() + ", "
                + getFuel().toString() + ", " + getTyre().toString() + ", numberOfDoors=" + this.numberOfDoors + "]";
    }
}

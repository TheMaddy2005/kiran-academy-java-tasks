package task39;

import java.util.Scanner;

public class Car extends Vehicle {

    private int numberOfDoors;
    private String fuelType;

    public Car() {
        super();
        numberOfDoors = 0;
        fuelType = "Not given";
    }

    public Car(String vehicleNumber, String brand, double price, int numberOfDoors, String fuelType) {
        super(vehicleNumber, brand, price);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter number of doors: ");
        setNumberOfDoors(sc.nextInt());
        sc.nextLine();
        System.out.print("Enter fuel type: ");
        setFuelType(sc.nextLine());
    }

    public void show() {
        super.show();
        System.out.println("Number of doors: " + numberOfDoors);
        System.out.println("Fuel type      : " + fuelType);
    }
}

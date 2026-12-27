package task45;

import java.util.Scanner;

public class Truck extends Vehicle {

    private double loadCapacityInTons;

    public Truck() {
        super();
        this.loadCapacityInTons = 0.0;
    }

    public Truck(String vehicleNumber, String brand, double price, Fuel fuel, Tyre tyre, double loadCapacityInTons) {
        super(vehicleNumber, brand, price, fuel, tyre);
        this.loadCapacityInTons = loadCapacityInTons;
    }

    public double getLoadCapacityInTons() {
        return this.loadCapacityInTons;
    }

    public void setLoadCapacityInTons(double loadCapacityInTons) {
        this.loadCapacityInTons = loadCapacityInTons;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter load capacity in tons: ");
        this.setLoadCapacityInTons(sc.nextDouble());
        sc.nextLine();
        System.out.println();
    }

    public void show() {
        super.show();
        System.out.println("Load capacity  : " + this.loadCapacityInTons);
        System.out.println("toString()     : " + this.toString());
        System.out.println();
    }

    public String toString() {
        return "Truck[number=" + getVehicleNumber() + ", brand=" + getBrand() + ", price=" + getPrice() + ", "
                + getFuel().toString() + ", " + getTyre().toString() + ", loadCapacityInTons=" + this.loadCapacityInTons
                + "]";
    }
}

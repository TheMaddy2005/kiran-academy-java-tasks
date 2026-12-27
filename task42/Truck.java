package task42;

import java.util.Scanner;

public class Truck extends Vehicle {

    private double loadCapacityInTons;

    public Truck() {
        super();
        loadCapacityInTons = 0.0;
    }

    public Truck(String vehicleNumber, String brand, double price, double loadCapacityInTons) {
        super(vehicleNumber, brand, price);
        this.loadCapacityInTons = loadCapacityInTons;
    }

    public double getLoadCapacityInTons() {
        return loadCapacityInTons;
    }

    public void setLoadCapacityInTons(double loadCapacityInTons) {
        this.loadCapacityInTons = loadCapacityInTons;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter load capacity in tons: ");
        setLoadCapacityInTons(sc.nextDouble());
        sc.nextLine();
    }

    public void show() {
        super.show();
        System.out.println("Load capacity  : " + loadCapacityInTons);
    }
}

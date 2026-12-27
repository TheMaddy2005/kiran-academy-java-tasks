package task30;

import java.util.Scanner;

public class Vehicle {

    private String vehicleNumber;
    private String brand;
    private double price;
    private Fuel fuel;
    private Tyre tyre;

    public Vehicle() {
        this.vehicleNumber = "Not given";
        this.brand = "Not given";
        this.price = 0.0;
        this.fuel = new Fuel();
        this.tyre = new Tyre();
    }

    public Vehicle(String vehicleNumber, String brand, double price, Fuel fuel, Tyre tyre) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.price = price;
        this.fuel = fuel;
        this.tyre = tyre;
    }

    public String getVehicleNumber() {
        return this.vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getBrand() {
        return this.brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Fuel getFuel() {
        return this.fuel;
    }

    public void setFuel(Fuel fuel) {
        this.fuel = fuel;
    }

    public Tyre getTyre() {
        return this.tyre;
    }

    public void setTyre(Tyre tyre) {
        this.tyre = tyre;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter vehicle number: ");
        this.setVehicleNumber(sc.nextLine());
        System.out.print("Enter brand: ");
        this.setBrand(sc.nextLine());
        System.out.print("Enter price: ");
        this.setPrice(sc.nextDouble());
        sc.nextLine();
        this.fuel.accept(sc);
        this.tyre.accept(sc);
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Vehicle number : " + this.vehicleNumber);
        System.out.println("Brand          : " + this.brand);
        System.out.println("Price          : " + this.price);
        System.out.println("Vehicle has a fuel:");
        this.fuel.show();
        System.out.println("Vehicle has a tyre:");
        this.tyre.show();
    }

    public String toString() {
        return "Vehicle[number=" + this.vehicleNumber + ", brand=" + this.brand + ", price=" + this.price + ", "
                + this.fuel.toString() + ", " + this.tyre.toString() + "]";
    }
}

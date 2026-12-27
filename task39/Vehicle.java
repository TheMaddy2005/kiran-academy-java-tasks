package task39;

import java.util.Scanner;

public class Vehicle {

    private String vehicleNumber;
    private String brand;
    private double price;

    public Vehicle() {
        vehicleNumber = "Not given";
        brand = "Not given";
        price = 0.0;
    }

    public Vehicle(String vehicleNumber, String brand, double price) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.price = price;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter vehicle number: ");
        setVehicleNumber(sc.nextLine());
        System.out.print("Enter brand: ");
        setBrand(sc.nextLine());
        System.out.print("Enter price: ");
        setPrice(sc.nextDouble());
        sc.nextLine();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Vehicle number : " + vehicleNumber);
        System.out.println("Brand          : " + brand);
        System.out.println("Price          : " + price);
    }
}

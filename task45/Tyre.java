package task45;

import java.util.Scanner;

public class Tyre {

    private String brand;
    private double sizeInInches;
    private String type;

    public Tyre() {
        this.brand = "Not given";
        this.sizeInInches = 0.0;
        this.type = "Not given";
    }

    public Tyre(String brand, double sizeInInches, String type) {
        this.brand = brand;
        this.sizeInInches = sizeInInches;
        this.type = type;
    }

    public String getBrand() {
        return this.brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getSizeInInches() {
        return this.sizeInInches;
    }

    public void setSizeInInches(double sizeInInches) {
        this.sizeInInches = sizeInInches;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter tyre brand: ");
        this.setBrand(sc.nextLine());
        System.out.print("Enter tyre size in inches: ");
        this.setSizeInInches(sc.nextDouble());
        sc.nextLine();
        System.out.print("Enter tyre type: ");
        this.setType(sc.nextLine());
    }

    public void show() {
        System.out.println("Tyre brand      : " + this.brand);
        System.out.println("Tyre size       : " + this.sizeInInches);
        System.out.println("Tyre type       : " + this.type);
    }

    public String toString() {
        return "Tyre[brand=" + this.brand + ", sizeInInches=" + this.sizeInInches + ", type=" + this.type + "]";
    }
}

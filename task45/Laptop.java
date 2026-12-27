package task45;

import java.util.Scanner;

public class Laptop {

    private String brand;
    private int ramInGb;
    private double price;

    public Laptop() {
        brand = "Not given";
        ramInGb = 0;
        price = 0.0;
    }

    public Laptop(String brand, int ramInGb, double price) {
        this.brand = brand;
        this.ramInGb = ramInGb;
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getRamInGb() {
        return ramInGb;
    }

    public void setRamInGb(int ramInGb) {
        this.ramInGb = ramInGb;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter laptop brand: ");
        setBrand(sc.nextLine());
        System.out.print("Enter RAM in GB: ");
        setRamInGb(sc.nextInt());
        System.out.print("Enter laptop price: ");
        setPrice(sc.nextDouble());
        sc.nextLine();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Laptop brand : " + brand);
        System.out.println("RAM in GB    : " + ramInGb);
        System.out.println("Laptop price : " + price);
    }

    public String toString() {
        return "Laptop[brand=" + brand + ", ramInGb=" + ramInGb + ", price=" + price + "]";
    }
}

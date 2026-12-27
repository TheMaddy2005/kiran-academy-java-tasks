package task2;

import java.util.Scanner;

public class Car {

    private String carName;
    private String color;
    private double price;

    public Car() {
        carName = "Not given";
        color = "Not given";
        price = 0.0;
    }

    public Car(String carName, String color, double price) {
        this.carName = carName;
        this.color = color;
        this.price = price;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("Price cannot be negative.");
        } else {
            this.price = price;
        }
    }

    public void accept(Scanner sc) {
        System.out.print("Enter car name: ");
        setCarName(sc.nextLine());
        System.out.print("Enter car color: ");
        setColor(sc.nextLine());
        System.out.print("Enter car price: ");
        setPrice(sc.nextDouble());
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Car name  : " + carName);
        System.out.println("Car color : " + color);
        System.out.println("Car price : " + price);
        System.out.println();
    }

    public void showColor(String heading) {
        System.out.println(heading + "color = " + color);
    }
}

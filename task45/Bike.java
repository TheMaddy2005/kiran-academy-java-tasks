package task45;

import java.util.Scanner;

public class Bike extends Vehicle {

    private int engineCc;

    public Bike() {
        super();
        this.engineCc = 0;
    }

    public Bike(String vehicleNumber, String brand, double price, Fuel fuel, Tyre tyre, int engineCc) {
        super(vehicleNumber, brand, price, fuel, tyre);
        this.engineCc = engineCc;
    }

    public int getEngineCc() {
        return this.engineCc;
    }

    public void setEngineCc(int engineCc) {
        this.engineCc = engineCc;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter engine cc: ");
        this.setEngineCc(sc.nextInt());
        sc.nextLine();
        System.out.println();
    }

    public void show() {
        super.show();
        System.out.println("Engine cc      : " + this.engineCc);
        System.out.println("toString()     : " + this.toString());
        System.out.println();
    }

    public String toString() {
        return "Bike[number=" + getVehicleNumber() + ", brand=" + getBrand() + ", price=" + getPrice() + ", "
                + getFuel().toString() + ", " + getTyre().toString() + ", engineCc=" + this.engineCc + "]";
    }
}

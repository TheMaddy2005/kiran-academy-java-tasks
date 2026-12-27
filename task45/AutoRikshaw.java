package task45;

import java.util.Scanner;

public class AutoRikshaw extends Vehicle {

    private int seatingCapacity;

    public AutoRikshaw() {
        super();
        this.seatingCapacity = 0;
    }

    public AutoRikshaw(String vehicleNumber, String brand, double price, Fuel fuel, Tyre tyre, int seatingCapacity) {
        super(vehicleNumber, brand, price, fuel, tyre);
        this.seatingCapacity = seatingCapacity;
    }

    public int getSeatingCapacity() {
        return this.seatingCapacity;
    }

    public void setSeatingCapacity(int seatingCapacity) {
        this.seatingCapacity = seatingCapacity;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter seating capacity: ");
        this.setSeatingCapacity(sc.nextInt());
        sc.nextLine();
        System.out.println();
    }

    public void show() {
        super.show();
        System.out.println("Seating capacity: " + this.seatingCapacity);
        System.out.println("toString()     : " + this.toString());
        System.out.println();
    }

    public String toString() {
        return "AutoRikshaw[number=" + getVehicleNumber() + ", brand=" + getBrand() + ", price=" + getPrice() + ", "
                + getFuel().toString() + ", " + getTyre().toString() + ", seatingCapacity=" + this.seatingCapacity + "]";
    }
}

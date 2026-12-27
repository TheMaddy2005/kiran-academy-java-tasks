package task39;

import java.util.Scanner;

public class AutoRikshaw extends Vehicle {

    private int seatingCapacity;

    public AutoRikshaw() {
        super();
        seatingCapacity = 0;
    }

    public AutoRikshaw(String vehicleNumber, String brand, double price, int seatingCapacity) {
        super(vehicleNumber, brand, price);
        this.seatingCapacity = seatingCapacity;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    public void setSeatingCapacity(int seatingCapacity) {
        this.seatingCapacity = seatingCapacity;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter seating capacity: ");
        setSeatingCapacity(sc.nextInt());
        sc.nextLine();
    }

    public void show() {
        super.show();
        System.out.println("Seating capacity: " + seatingCapacity);
    }
}

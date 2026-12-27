package task39;

import java.util.Scanner;

public class Bike extends Vehicle {

    private int engineCc;

    public Bike() {
        super();
        engineCc = 0;
    }

    public Bike(String vehicleNumber, String brand, double price, int engineCc) {
        super(vehicleNumber, brand, price);
        this.engineCc = engineCc;
    }

    public int getEngineCc() {
        return engineCc;
    }

    public void setEngineCc(int engineCc) {
        this.engineCc = engineCc;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter engine cc: ");
        setEngineCc(sc.nextInt());
        sc.nextLine();
    }

    public void show() {
        super.show();
        System.out.println("Engine cc      : " + engineCc);
    }
}

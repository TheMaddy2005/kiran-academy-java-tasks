package task48;

import java.util.Scanner;

public class Diesel extends Fuel {

    private String pumpName;

    public Diesel() {
        super();
        this.pumpName = "Not given";
    }

    public Diesel(String fuelName, double pricePerLitre, String pumpName) {
        super(fuelName, pricePerLitre);
        this.pumpName = pumpName;
    }

    public String getPumpName() {
        return this.pumpName;
    }

    public void setPumpName(String pumpName) {
        this.pumpName = pumpName;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter pump name: ");
        this.setPumpName(sc.nextLine());
    }

    public void show() {
        super.show();
        System.out.println("Pump name       : " + this.pumpName);
    }

    public String toString() {
        return "Diesel[name=" + getFuelName() + ", pricePerLitre=" + getPricePerLitre() + ", pumpName="
                + this.pumpName + "]";
    }
}

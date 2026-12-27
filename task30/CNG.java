package task30;

import java.util.Scanner;

public class CNG extends Fuel {

    private double cylinderCapacityInKg;

    public CNG() {
        super();
        this.cylinderCapacityInKg = 0.0;
    }

    public CNG(String fuelName, double pricePerLitre, double cylinderCapacityInKg) {
        super(fuelName, pricePerLitre);
        this.cylinderCapacityInKg = cylinderCapacityInKg;
    }

    public double getCylinderCapacityInKg() {
        return this.cylinderCapacityInKg;
    }

    public void setCylinderCapacityInKg(double cylinderCapacityInKg) {
        this.cylinderCapacityInKg = cylinderCapacityInKg;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter cylinder capacity in kg: ");
        this.setCylinderCapacityInKg(sc.nextDouble());
        sc.nextLine();
    }

    public void show() {
        super.show();
        System.out.println("Cylinder in kg  : " + this.cylinderCapacityInKg);
    }

    public String toString() {
        return "CNG[name=" + getFuelName() + ", pricePerLitre=" + getPricePerLitre() + ", cylinderCapacityInKg="
                + this.cylinderCapacityInKg + "]";
    }
}

package task30;

import java.util.Scanner;

public class Fuel {

    private String fuelName;
    private double pricePerLitre;

    public Fuel() {
        this.fuelName = "Not given";
        this.pricePerLitre = 0.0;
    }

    public Fuel(String fuelName, double pricePerLitre) {
        this.fuelName = fuelName;
        this.pricePerLitre = pricePerLitre;
    }

    public String getFuelName() {
        return this.fuelName;
    }

    public void setFuelName(String fuelName) {
        this.fuelName = fuelName;
    }

    public double getPricePerLitre() {
        return this.pricePerLitre;
    }

    public void setPricePerLitre(double pricePerLitre) {
        this.pricePerLitre = pricePerLitre;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter fuel name: ");
        this.setFuelName(sc.nextLine());
        System.out.print("Enter price per litre: ");
        this.setPricePerLitre(sc.nextDouble());
        sc.nextLine();
    }

    public void show() {
        System.out.println("Fuel name       : " + this.fuelName);
        System.out.println("Price per litre : " + this.pricePerLitre);
    }

    public String toString() {
        return "Fuel[name=" + this.fuelName + ", pricePerLitre=" + this.pricePerLitre + "]";
    }
}

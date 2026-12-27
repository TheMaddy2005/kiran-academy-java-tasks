package task41;

import java.util.Scanner;

public class Fuel {

    private String fuelName;
    private double pricePerLitre;

    public Fuel() {
        fuelName = "Not given";
        pricePerLitre = 0.0;
    }

    public Fuel(String fuelName, double pricePerLitre) {
        this.fuelName = fuelName;
        this.pricePerLitre = pricePerLitre;
    }

    public String getFuelName() {
        return fuelName;
    }

    public void setFuelName(String fuelName) {
        this.fuelName = fuelName;
    }

    public double getPricePerLitre() {
        return pricePerLitre;
    }

    public void setPricePerLitre(double pricePerLitre) {
        this.pricePerLitre = pricePerLitre;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter fuel name: ");
        setFuelName(sc.nextLine());
        System.out.print("Enter price per litre: ");
        setPricePerLitre(sc.nextDouble());
        sc.nextLine();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Fuel name       : " + fuelName);
        System.out.println("Price per litre : " + pricePerLitre);
    }
}

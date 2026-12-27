package task48;

import java.util.Scanner;

public class Petrol extends Fuel {

    private int octaneRating;

    public Petrol() {
        super();
        this.octaneRating = 0;
    }

    public Petrol(String fuelName, double pricePerLitre, int octaneRating) {
        super(fuelName, pricePerLitre);
        this.octaneRating = octaneRating;
    }

    public int getOctaneRating() {
        return this.octaneRating;
    }

    public void setOctaneRating(int octaneRating) {
        this.octaneRating = octaneRating;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter octane rating: ");
        this.setOctaneRating(sc.nextInt());
        sc.nextLine();
    }

    public void show() {
        super.show();
        System.out.println("Octane rating   : " + this.octaneRating);
    }

    public String toString() {
        return "Petrol[name=" + getFuelName() + ", pricePerLitre=" + getPricePerLitre() + ", octaneRating="
                + this.octaneRating + "]";
    }
}

package task38;

import java.util.Scanner;

public class Petrol extends Fuel {

    private String pumpName;
    private int octaneRating;

    public Petrol() {
        super();
        pumpName = "Not given";
        octaneRating = 0;
    }

    public Petrol(String fuelName, double pricePerLitre, String pumpName, int octaneRating) {
        super(fuelName, pricePerLitre);
        this.pumpName = pumpName;
        this.octaneRating = octaneRating;
    }

    public String getPumpName() {
        return pumpName;
    }

    public void setPumpName(String pumpName) {
        this.pumpName = pumpName;
    }

    public int getOctaneRating() {
        return octaneRating;
    }

    public void setOctaneRating(int octaneRating) {
        this.octaneRating = octaneRating;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter pump name: ");
        setPumpName(sc.nextLine());
        System.out.print("Enter octane rating: ");
        setOctaneRating(sc.nextInt());
        sc.nextLine();
        System.out.println();
    }

    public void show() {
        super.show();
        System.out.println("Pump name     : " + pumpName);
        System.out.println("Octane rating : " + octaneRating);
        System.out.println();
    }
}

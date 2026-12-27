package task23;

import java.util.Scanner;

public class Diesel extends Fuel {

    private String pumpName;
    private double litresFilled;

    public Diesel() {
        super();
        pumpName = "Not given";
        litresFilled = 0.0;
    }

    public Diesel(String fuelName, double pricePerLitre, String pumpName, double litresFilled) {
        super(fuelName, pricePerLitre);
        this.pumpName = pumpName;
        this.litresFilled = litresFilled;
    }

    public String getPumpName() {
        return pumpName;
    }

    public void setPumpName(String pumpName) {
        this.pumpName = pumpName;
    }

    public double getLitresFilled() {
        return litresFilled;
    }

    public void setLitresFilled(double litresFilled) {
        this.litresFilled = litresFilled;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter pump name: ");
        setPumpName(sc.nextLine());
        System.out.print("Enter litres filled: ");
        setLitresFilled(sc.nextDouble());
        sc.nextLine();
        System.out.println();
    }

    public void show() {
        super.show();
        System.out.println("Pump name     : " + pumpName);
        System.out.println("Litres filled : " + litresFilled);
        System.out.println();
    }
}

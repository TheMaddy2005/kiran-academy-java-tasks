package task40;

import java.util.Scanner;

public class Metal {

    private String metalName;
    private double purity;
    private double ratePerGram;

    public Metal() {
        metalName = "Not given";
        purity = 0.0;
        ratePerGram = 0.0;
    }

    public Metal(String metalName, double purity, double ratePerGram) {
        this.metalName = metalName;
        this.purity = purity;
        this.ratePerGram = ratePerGram;
    }

    public String getMetalName() {
        return metalName;
    }

    public void setMetalName(String metalName) {
        this.metalName = metalName;
    }

    public double getPurity() {
        return purity;
    }

    public void setPurity(double purity) {
        this.purity = purity;
    }

    public double getRatePerGram() {
        return ratePerGram;
    }

    public void setRatePerGram(double ratePerGram) {
        this.ratePerGram = ratePerGram;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter metal name: ");
        setMetalName(sc.nextLine());
        System.out.print("Enter purity: ");
        setPurity(sc.nextDouble());
        System.out.print("Enter rate per gram: ");
        setRatePerGram(sc.nextDouble());
        sc.nextLine();
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Metal name    : " + metalName);
        System.out.println("Purity        : " + purity);
        System.out.println("Rate per gram : " + ratePerGram);
    }
}

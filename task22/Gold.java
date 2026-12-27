package task22;

import java.util.Scanner;

public class Gold extends Metal {

    private String jewelleryType;
    private double weightInGrams;

    public Gold() {
        super();
        jewelleryType = "Not given";
        weightInGrams = 0.0;
    }

    public Gold(String metalName, double purity, double ratePerGram, String jewelleryType, double weightInGrams) {
        super(metalName, purity, ratePerGram);
        this.jewelleryType = jewelleryType;
        this.weightInGrams = weightInGrams;
    }

    public String getJewelleryType() {
        return jewelleryType;
    }

    public void setJewelleryType(String jewelleryType) {
        this.jewelleryType = jewelleryType;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    public void setWeightInGrams(double weightInGrams) {
        this.weightInGrams = weightInGrams;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter jewellery type: ");
        setJewelleryType(sc.nextLine());
        System.out.print("Enter weight in grams: ");
        setWeightInGrams(sc.nextDouble());
        sc.nextLine();
        System.out.println();
    }

    public void show() {
        super.show();
        System.out.println("Jewellery type : " + jewelleryType);
        System.out.println("Weight in grams: " + weightInGrams);
        System.out.println();
    }
}

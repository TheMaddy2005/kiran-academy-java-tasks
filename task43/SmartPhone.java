package task43;

import java.util.Scanner;

public class SmartPhone extends Phone {

    private String operatingSystem;
    private double screenSizeInInches;

    public SmartPhone() {
        super();
        operatingSystem = "Not given";
        screenSizeInInches = 0.0;
    }

    public SmartPhone(String phoneNumber, String brand, String operatingSystem, double screenSizeInInches) {
        super(phoneNumber, brand);
        this.operatingSystem = operatingSystem;
        this.screenSizeInInches = screenSizeInInches;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    public double getScreenSizeInInches() {
        return screenSizeInInches;
    }

    public void setScreenSizeInInches(double screenSizeInInches) {
        this.screenSizeInInches = screenSizeInInches;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter operating system: ");
        setOperatingSystem(sc.nextLine());
        System.out.print("Enter screen size in inches: ");
        setScreenSizeInInches(sc.nextDouble());
        sc.nextLine();
        System.out.println();
    }

    public void show() {
        super.show();
        System.out.println("Operating system: " + operatingSystem);
        System.out.println("Screen inches   : " + screenSizeInInches);
        System.out.println("toString()      : " + toString());
        System.out.println();
    }

    public String toString() {
        return "SmartPhone[number=" + getPhoneNumber() + ", brand=" + getBrand() + ", operatingSystem="
                + operatingSystem + ", screenSizeInInches=" + screenSizeInInches + "]";
    }
}

package task29;

import java.util.Scanner;

public class Phone {

    private String phoneNumber;
    private String model;

    public Phone() {
        this.phoneNumber = "Not given";
        this.model = "Not given";
    }

    public Phone(String phoneNumber, String model) {
        this.phoneNumber = phoneNumber;
        this.model = model;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter phone number: ");
        this.setPhoneNumber(sc.nextLine());
        System.out.print("Enter phone model: ");
        this.setModel(sc.nextLine());
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Phone number : " + this.phoneNumber);
        System.out.println("Phone model  : " + this.model);
    }

    public String toString() {
        return "Phone[number=" + this.phoneNumber + ", model=" + this.model + "]";
    }
}

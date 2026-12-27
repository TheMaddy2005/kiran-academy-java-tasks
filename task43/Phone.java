package task43;

import java.util.Scanner;

public class Phone {

    private String phoneNumber;
    private String brand;

    public Phone() {
        phoneNumber = "Not given";
        brand = "Not given";
    }

    public Phone(String phoneNumber, String brand) {
        this.phoneNumber = phoneNumber;
        this.brand = brand;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter phone number: ");
        setPhoneNumber(sc.nextLine());
        System.out.print("Enter brand: ");
        setBrand(sc.nextLine());
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Phone number : " + phoneNumber);
        System.out.println("Brand        : " + brand);
    }

    public String toString() {
        return "Phone[number=" + phoneNumber + ", brand=" + brand + "]";
    }
}

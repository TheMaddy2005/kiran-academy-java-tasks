package task46;

import java.util.Scanner;

public class LandLinePhone extends Phone {

    private String extensionNumber;

    public LandLinePhone() {
        super();
        extensionNumber = "Not given";
    }

    public LandLinePhone(String phoneNumber, String brand, String extensionNumber) {
        super(phoneNumber, brand);
        this.extensionNumber = extensionNumber;
    }

    public String getExtensionNumber() {
        return extensionNumber;
    }

    public void setExtensionNumber(String extensionNumber) {
        this.extensionNumber = extensionNumber;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter extension number: ");
        setExtensionNumber(sc.nextLine());
        System.out.println();
    }

    public void show() {
        super.show();
        System.out.println("Extension    : " + extensionNumber);
        System.out.println("toString()   : " + toString());
        System.out.println();
    }

    public String toString() {
        return "LandLinePhone[number=" + getPhoneNumber() + ", brand=" + getBrand() + ", extensionNumber="
                + extensionNumber + "]";
    }
}

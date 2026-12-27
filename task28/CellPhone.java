package task28;

import java.util.Scanner;

public class CellPhone extends Phone {

    private String networkType;

    public CellPhone() {
        super();
        networkType = "Not given";
    }

    public CellPhone(String phoneNumber, String brand, String networkType) {
        super(phoneNumber, brand);
        this.networkType = networkType;
    }

    public String getNetworkType() {
        return networkType;
    }

    public void setNetworkType(String networkType) {
        this.networkType = networkType;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter network type: ");
        setNetworkType(sc.nextLine());
        System.out.println();
    }

    public void show() {
        super.show();
        System.out.println("Network type : " + networkType);
        System.out.println("toString()   : " + toString());
        System.out.println();
    }

    public String toString() {
        return "CellPhone[number=" + getPhoneNumber() + ", brand=" + getBrand() + ", networkType=" + networkType + "]";
    }
}

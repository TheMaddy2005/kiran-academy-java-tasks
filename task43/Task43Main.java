package task43;

import java.util.Scanner;

public class Task43Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CellPhone firstCellPhone = new CellPhone();
        firstCellPhone.showHeading("CellPhone 1: created with the non-parameterized constructor");
        firstCellPhone.accept(sc);
        firstCellPhone.showHeading("CellPhone 1 details:");
        firstCellPhone.show();

        SmartPhone firstSmartPhone = new SmartPhone("9876543210", "Samsung", "Android", 6.5);
        firstSmartPhone.showHeading("SmartPhone 1: created with the parameterized constructor");
        firstSmartPhone.showHeading("SmartPhone 1 details:");
        firstSmartPhone.show();

        LandLinePhone firstLandLinePhone = new LandLinePhone("02023456789", "Beetel", "214");
        firstLandLinePhone.showHeading("LandLinePhone 1: created with the parameterized constructor");
        firstLandLinePhone.showHeading("LandLinePhone 1 details:");
        firstLandLinePhone.show();

        Phone firstPhone = new Phone("9876543210", "Samsung");
        firstPhone.showHeading("Phone 1: created with the parameterized constructor");
        firstPhone.showHeading("Phone 1 details:");
        firstPhone.show();

        sc.close();
    }
}

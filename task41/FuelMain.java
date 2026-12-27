package task41;

import java.util.Scanner;

public class FuelMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Petrol firstPetrol = new Petrol();
        firstPetrol.showHeading("Petrol 1: created with the non-parameterized constructor");
        firstPetrol.accept(sc);
        firstPetrol.showHeading("Petrol 1 details:");
        firstPetrol.show();

        Petrol secondPetrol = new Petrol("Petrol", 106.50, "Kiran Pump", 91);
        secondPetrol.showHeading("Petrol 2: created with the parameterized constructor");
        secondPetrol.showHeading("Petrol 2 details:");
        secondPetrol.show();

        Diesel firstDiesel = new Diesel("Diesel", 94.20, "Kiran Pump", 25.0);
        firstDiesel.showHeading("Diesel 1: created with the parameterized constructor");
        firstDiesel.showHeading("Diesel 1 details:");
        firstDiesel.show();

        Fuel firstFuel = new Fuel("Petrol", 106.50);
        firstFuel.showHeading("Fuel 1: created with the parameterized constructor");
        firstFuel.showHeading("Fuel 1 details:");
        firstFuel.show();

        sc.close();
    }
}

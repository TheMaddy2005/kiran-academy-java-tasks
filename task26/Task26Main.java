package task26;

import java.util.Scanner;

public class Task26Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Building firstBuilding = new Building();
        firstBuilding.showHeading("Building 1: created with the non-parameterized constructor, which creates its own Lift");
        firstBuilding.accept(sc);
        firstBuilding.showHeading("Building 1 details:");
        firstBuilding.show();

        Building secondBuilding = new Building("Kiran Arcade", 7, new Lift(2, 8, 4));
        secondBuilding.showHeading("Building 2: created with the parameterized constructor and a Lift passed in");
        secondBuilding.showHeading("Building 2 details:");
        secondBuilding.show();

        sc.close();
    }
}

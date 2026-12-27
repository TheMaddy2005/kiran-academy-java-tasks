package task40;

import java.util.Scanner;

public class MetalMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Gold firstGold = new Gold();
        firstGold.showHeading("Gold 1: created with the non-parameterized constructor");
        firstGold.accept(sc);
        firstGold.showHeading("Gold 1 details:");
        firstGold.show();

        Gold secondGold = new Gold("Gold", 22.0, 6250.00, "Chain", 12.5);
        secondGold.showHeading("Gold 2: created with the parameterized constructor");
        secondGold.showHeading("Gold 2 details:");
        secondGold.show();

        Metal firstMetal = new Metal("Gold", 18.0, 5100.00);
        firstMetal.showHeading("Metal 1: created with the parameterized constructor");
        firstMetal.showHeading("Metal 1 details:");
        firstMetal.show();

        sc.close();
    }
}

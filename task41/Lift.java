package task41;

import java.util.Scanner;

public class Lift {

    private int liftNumber;
    private int capacityInPersons;
    private int currentFloor;

    public Lift() {
        liftNumber = 0;
        capacityInPersons = 0;
        currentFloor = 0;
    }

    public Lift(int liftNumber, int capacityInPersons, int currentFloor) {
        this.liftNumber = liftNumber;
        this.capacityInPersons = capacityInPersons;
        this.currentFloor = currentFloor;
    }

    public int getLiftNumber() {
        return liftNumber;
    }

    public void setLiftNumber(int liftNumber) {
        this.liftNumber = liftNumber;
    }

    public int getCapacityInPersons() {
        return capacityInPersons;
    }

    public void setCapacityInPersons(int capacityInPersons) {
        this.capacityInPersons = capacityInPersons;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter lift number: ");
        setLiftNumber(sc.nextInt());
        System.out.print("Enter capacity in persons: ");
        setCapacityInPersons(sc.nextInt());
        System.out.print("Enter current floor: ");
        setCurrentFloor(sc.nextInt());
        sc.nextLine();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Lift number       : " + liftNumber);
        System.out.println("Capacity in persons: " + capacityInPersons);
        System.out.println("Current floor     : " + currentFloor);
    }

    public String toString() {
        return "Lift[number=" + liftNumber + ", capacityInPersons=" + capacityInPersons + ", currentFloor="
                + currentFloor + "]";
    }
}

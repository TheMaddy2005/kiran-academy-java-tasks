package task26;

import java.util.Scanner;

public class Building {

    private String buildingName;
    private int numberOfFloors;
    private Lift lift;

    public Building() {
        buildingName = "Not given";
        numberOfFloors = 0;
        lift = new Lift();
    }

    public Building(String buildingName, int numberOfFloors, Lift lift) {
        this.buildingName = buildingName;
        this.numberOfFloors = numberOfFloors;
        this.lift = lift;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }

    public Lift getLift() {
        return lift;
    }

    public void setLift(Lift lift) {
        this.lift = lift;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter building name: ");
        setBuildingName(sc.nextLine());
        System.out.print("Enter number of floors: ");
        setNumberOfFloors(sc.nextInt());
        sc.nextLine();
        lift.accept(sc);
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Building name    : " + buildingName);
        System.out.println("Number of floors : " + numberOfFloors);
        System.out.println("Building has a lift:");
        lift.show();
        System.out.println("toString()       : " + toString());
        System.out.println();
    }

    public String toString() {
        return "Building[name=" + buildingName + ", numberOfFloors=" + numberOfFloors + ", " + lift.toString() + "]";
    }
}

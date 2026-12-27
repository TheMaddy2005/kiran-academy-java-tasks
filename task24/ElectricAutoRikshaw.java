package task24;

import java.util.Scanner;

public class ElectricAutoRikshaw extends AutoRikshaw {

    private double batteryCapacityInKwh;
    private double rangeInKm;

    public ElectricAutoRikshaw() {
        super();
        batteryCapacityInKwh = 0.0;
        rangeInKm = 0.0;
    }

    public ElectricAutoRikshaw(String vehicleNumber, String brand, double price, int seatingCapacity,
            double batteryCapacityInKwh, double rangeInKm) {
        super(vehicleNumber, brand, price, seatingCapacity);
        this.batteryCapacityInKwh = batteryCapacityInKwh;
        this.rangeInKm = rangeInKm;
    }

    public double getBatteryCapacityInKwh() {
        return batteryCapacityInKwh;
    }

    public void setBatteryCapacityInKwh(double batteryCapacityInKwh) {
        this.batteryCapacityInKwh = batteryCapacityInKwh;
    }

    public double getRangeInKm() {
        return rangeInKm;
    }

    public void setRangeInKm(double rangeInKm) {
        this.rangeInKm = rangeInKm;
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter battery capacity in kWh: ");
        setBatteryCapacityInKwh(sc.nextDouble());
        System.out.print("Enter range in km: ");
        setRangeInKm(sc.nextDouble());
        sc.nextLine();
    }

    public void show() {
        super.show();
        System.out.println("Battery kWh    : " + batteryCapacityInKwh);
        System.out.println("Range in km    : " + rangeInKm);
    }
}

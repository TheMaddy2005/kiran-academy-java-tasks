import java.util.Scanner;

public class Car {

    private String carName;
    private String color;
    private double price;

    public Car() {
        carName = "Not given";
        color = "Not given";
        price = 0.0;
    }

    public Car(String carName, String color, double price) {
        this.carName = carName;
        this.color = color;
        this.price = price;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("Price cannot be negative.");
        } else {
            this.price = price;
        }
    }

    public void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter car name: ");
        carName = sc.nextLine();

        System.out.print("Enter car color: ");
        color = sc.nextLine();

        System.out.print("Enter car price: ");
        price = sc.nextDouble();
    }

    public void show() {
        System.out.println("Car name  : " + carName);
        System.out.println("Car color : " + color);
        System.out.println("Car price : " + price);
    }
}

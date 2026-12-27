import java.util.Scanner;

/*
 * Task 5 - class Car
 *
 * The task asks for:
 *  - properties of Car
 *  - a method to accept and show the properties
 *  - encapsulation
 *  - a non-parameterized constructor and a parameterized constructor
 *
 * Encapsulation means the properties are "private" (nobody outside this class
 * can change them directly). The outside world can only use the public
 * getter and setter methods, and the accept() and show() methods.
 */
public class Car {

    // Properties (fields) of a Car. private = data hiding.
    private String carName;
    private String color;
    private double price;

    // 1) Non-parameterized (default) constructor.
    //    It runs when we write "new Car()" with no values.
    public Car() {
        carName = "Not given";
        color = "Not given";
        price = 0.0;
    }

    // 2) Parameterized constructor.
    //    It runs when we write "new Car("i20", "White", 850000)".
    //    "this.carName" is the field, "carName" is the value we received.
    public Car(String carName, String color, double price) {
        this.carName = carName;
        this.color = color;
        this.price = price;
    }

    // ---- Getters and setters (encapsulation) ----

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

    // ---- Accept and show the properties ----

    // Accept: take the property values from the user (keyboard).
    public void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter car name: ");
        carName = sc.nextLine();

        System.out.print("Enter car color: ");
        color = sc.nextLine();

        System.out.print("Enter car price: ");
        price = sc.nextDouble();
    }

    // Show: print the property values on the screen.
    public void show() {
        System.out.println("Car name  : " + carName);
        System.out.println("Car color : " + color);
        System.out.println("Car price : " + price);
    }
}

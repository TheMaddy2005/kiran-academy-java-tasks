/*
 * Task 5 - main class.
 * It creates objects of Car in both ways: with the non-parameterized
 * constructor (then filling the values with accept()) and with the
 * parameterized constructor (values given directly).
 */
public class CarMain {

    public static void main(String[] args) {

        // ---- Object 1: non-parameterized constructor + accept() ----
        Car car1 = new Car(); // default values are set inside Car()
        System.out.println("Car 1: created with the non-parameterized constructor");
        car1.accept();        // user types the properties
        System.out.println();
        System.out.println("Car 1 details:");
        car1.show();

        // ---- Object 2: parameterized constructor ----
        Car car2 = new Car("Hyundai i20", "White", 850000.00);
        System.out.println();
        System.out.println("Car 2: created with the parameterized constructor");
        System.out.println("Car 2 details:");
        car2.show();

        // ---- Encapsulation: change one property through a setter ----
        car2.setPrice(825000.00);
        System.out.println();
        System.out.println("Car 2 after setPrice(825000.00):");
        car2.show();

        // A getter reads one property without touching the others.
        System.out.println();
        System.out.println("Reading one property with a getter: color = " + car2.getColor());
    }
}

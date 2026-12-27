public class CarMain {

    public static void main(String[] args) {

        Car car1 = new Car();
        System.out.println("Car 1: created with the non-parameterized constructor");
        car1.accept();
        System.out.println();
        System.out.println("Car 1 details:");
        car1.show();

        Car car2 = new Car("Hyundai i20", "White", 850000.00);
        System.out.println();
        System.out.println("Car 2: created with the parameterized constructor");
        System.out.println("Car 2 details:");
        car2.show();

        car2.setPrice(825000.00);
        System.out.println();
        System.out.println("Car 2 after setPrice(825000.00):");
        car2.show();

        System.out.println();
        System.out.println("Reading one property with a getter: color = " + car2.getColor());
    }
}

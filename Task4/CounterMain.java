/*
 * Task 4 - main class.
 * We create objects one by one and print the count after each step,
 * so it is easy to see the static counter going up.
 */
public class CounterMain {

    public static void main(String[] args) {

        System.out.println("Before creating any object:");
        Counter.showCount();

        // First object
        Counter c1 = new Counter();
        System.out.println();
        System.out.println("After creating 1 object:");
        Counter.showCount();

        // Two more objects
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        System.out.println();
        System.out.println("After creating 3 objects:");
        Counter.showCount();

        // The same count can be read with the getter method.
        System.out.println();
        System.out.println("Count read with getCount() = " + Counter.getCount());
    }
}

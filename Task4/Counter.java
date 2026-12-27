/*
 * Task 4
 * Write a program to print the count of objects created of a class.
 *
 * How it works:
 *  - A "static" variable belongs to the class itself, not to one object.
 *    Every object of the class shares the same single copy of it.
 *  - So we keep one static variable called "count", and we add 1 to it
 *    inside the constructor.
 *  - A constructor runs every time we write "new Counter()".
 *    That means "count" always tells us how many objects we have created.
 */
public class Counter {

    // static = shared by all objects. It starts at 0.
    private static int count = 0;

    // This constructor runs for every new object.
    public Counter() {
        count++; // one more object is created, so add 1
    }

    // A static method is called with the class name: Counter.getCount()
    public static int getCount() {
        return count;
    }

    // Print the count inside a sentence.
    public static void showCount() {
        System.out.println("Objects created so far: " + count);
    }
}

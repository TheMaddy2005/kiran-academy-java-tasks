package task1;

public class Task1Main {

    public static void main(String[] args) {
        Counter.showHeading("Before creating any object:");
        Counter.showCount();

        Counter firstCounter = new Counter();
        Counter.showHeading("After creating 1 object:");
        Counter.showCount();

        Counter secondCounter = new Counter();
        Counter thirdCounter = new Counter();
        Counter.showHeading("After creating 3 objects:");
        Counter.showCount();

        Counter.showTotal();
    }
}

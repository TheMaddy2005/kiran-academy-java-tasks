public class CounterMain {

    public static void main(String[] args) {

        System.out.println("Before creating any object:");
        Counter.showCount();

        Counter c1 = new Counter();
        System.out.println();
        System.out.println("After creating 1 object:");
        Counter.showCount();

        Counter c2 = new Counter();
        Counter c3 = new Counter();
        System.out.println();
        System.out.println("After creating 3 objects:");
        Counter.showCount();

        System.out.println();
        System.out.println("Count read with getCount() = " + Counter.getCount());
    }
}

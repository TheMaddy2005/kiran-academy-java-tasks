package task4;

public class Counter {

    private static int count = 0;

    public Counter() {
        count++;
    }

    public static int getCount() {
        return count;
    }

    public static void showHeading(String heading) {
        System.out.println(heading);
    }

    public static void showCount() {
        System.out.println("Objects created so far: " + count);
        System.out.println();
    }

    public static void showTotal() {
        System.out.println("Count read with getCount() = " + count);
    }
}

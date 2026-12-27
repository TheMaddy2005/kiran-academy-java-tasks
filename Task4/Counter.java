public class Counter {

    private static int count = 0;

    public Counter() {
        count++;
    }

    public static int getCount() {
        return count;
    }

    public static void showCount() {
        System.out.println("Objects created so far: " + count);
    }
}

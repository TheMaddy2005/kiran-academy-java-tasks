package practice3;

public class ArrayPrint {

    public static void printValues(int[] values, boolean fromRight) {
        if (values == null || values.length == 0) {
            System.out.print("none");
            return;
        }
        for (int i = 0; i < values.length; i++) {
            int index = fromRight ? values.length - 1 - i : i;
            System.out.print(values[index] + " ");
        }
    }
}

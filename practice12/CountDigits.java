package practice12;

import java.util.Scanner;

public class CountDigits {

    private String text;

    public CountDigits() {
        text = "";
    }

    public CountDigits(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter a string: ");
        setText(sc.nextLine());
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("String: " + text);
        System.out.println();
    }

    public int countDigits() {
        int count = 0;
        if (text == null) {
            return count;
        }
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= '0' && ch <= '9') {
                count++;
            }
        }
        return count;
    }

    public void showCount(String heading) {
        System.out.println(heading + countDigits());
        System.out.println();
    }
}

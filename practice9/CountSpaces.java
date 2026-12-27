package practice9;

import java.util.Scanner;

public class CountSpaces {

    private String text;

    public CountSpaces() {
        text = "";
    }

    public CountSpaces(String text) {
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

    public int countSpaces() {
        int count = 0;
        if (text == null) {
            return count;
        }
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                count++;
            }
        }
        return count;
    }

    public void showCount(String heading) {
        System.out.println(heading + countSpaces());
        System.out.println();
    }
}

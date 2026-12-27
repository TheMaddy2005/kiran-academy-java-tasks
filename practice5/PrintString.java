package practice5;

import java.util.Scanner;

public class PrintString {

    private String text;

    public PrintString() {
        text = "";
    }

    public PrintString(String text) {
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

    public void showText(String heading) {
        System.out.println(heading);
        if (text == null || text.isEmpty()) {
            System.out.println("none, the string is empty.");
        } else {
            System.out.println(text);
        }
        System.out.println();
    }
}

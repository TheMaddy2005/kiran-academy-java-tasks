package task30;

import java.util.Scanner;

public class RemoveSpaces {

    private String text;

    public RemoveSpaces() {
        text = "";
    }

    public RemoveSpaces(String text) {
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

    public String removeSpaces() {
        String result = "";
        if (text == null) {
            return result;
        }
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch != ' ') {
                result = result + ch;
            }
        }
        return result;
    }

    public void showWithoutSpaces(String heading) {
        if (text == null || text.isEmpty()) {
            System.out.println(heading + "none, the string is empty.");
            System.out.println();
            return;
        }
        System.out.println(heading + removeSpaces());
        System.out.println();
    }
}

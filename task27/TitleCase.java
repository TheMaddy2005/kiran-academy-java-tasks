package task27;

import java.util.Scanner;

public class TitleCase {

    private String text;

    public TitleCase() {
        text = "";
    }

    public TitleCase(String text) {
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

    public String toTitleCase() {
        String title = "";
        if (text == null) {
            return title;
        }
        boolean startOfWord = true;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == ' ') {
                title = title + ch;
                startOfWord = true;
            } else if (startOfWord) {
                if (ch >= 'a' && ch <= 'z') {
                    ch = (char) (ch - 32);
                }
                title = title + ch;
                startOfWord = false;
            } else {
                if (ch >= 'A' && ch <= 'Z') {
                    ch = (char) (ch + 32);
                }
                title = title + ch;
            }
        }
        return title;
    }

    public void showTitle(String heading) {
        if (text == null || text.isEmpty()) {
            System.out.println(heading + "none, the string is empty.");
            System.out.println();
            return;
        }
        System.out.println(heading + toTitleCase());
        System.out.println();
    }
}

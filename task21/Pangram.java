package task21;

import java.util.Scanner;

public class Pangram {

    private String text;

    public Pangram() {
        text = "";
    }

    public Pangram(String text) {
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

    public boolean isPangram() {
        if (text == null) {
            return false;
        }
        boolean[] seen = new boolean[26];
        int letters = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
            }
            if (ch >= 'a' && ch <= 'z' && !seen[ch - 'a']) {
                seen[ch - 'a'] = true;
                letters++;
            }
        }
        return letters == 26;
    }

    public void showResult(String heading) {
        if (text == null || text.isEmpty()) {
            System.out.println(heading + "cannot check, the string is empty.");
            System.out.println();
            return;
        }
        if (isPangram()) {
            System.out.println(heading + "pangram");
        } else {
            System.out.println(heading + "not a pangram");
        }
        System.out.println();
    }
}

package task32;

import java.util.Scanner;

public class ReverseSentence {

    private String text;

    public ReverseSentence() {
        text = "";
    }

    public ReverseSentence(String text) {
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

    public String reverseSentence() {
        if (text == null) {
            return "";
        }
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return "";
        }
        String[] words = trimmed.split(" +");
        String result = "";
        for (int i = words.length - 1; i >= 0; i--) {
            result = result + words[i];
            if (i > 0) {
                result = result + " ";
            }
        }
        return result;
    }

    public void showReversedSentence(String heading) {
        if (text == null || text.trim().isEmpty()) {
            System.out.println(heading + "none, the string is empty.");
            System.out.println();
            return;
        }
        System.out.println(heading + reverseSentence());
        System.out.println();
    }
}

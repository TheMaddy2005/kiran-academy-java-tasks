package task31;

import java.util.Scanner;

public class ReverseEachWord {

    private String text;

    public ReverseEachWord() {
        text = "";
    }

    public ReverseEachWord(String text) {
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

    public String reverseEachWord() {
        String result = "";
        if (text == null) {
            return result;
        }
        String word = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == ' ') {
                result = result + reverseWord(word) + ch;
                word = "";
            } else {
                word = word + ch;
            }
        }
        result = result + reverseWord(word);
        return result;
    }

    private String reverseWord(String word) {
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }
        return reversed;
    }

    public void showReversedWords(String heading) {
        if (text == null || text.isEmpty()) {
            System.out.println(heading + "none, the string is empty.");
            System.out.println();
            return;
        }
        System.out.println(heading + reverseEachWord());
        System.out.println();
    }
}

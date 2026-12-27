package practice6;

import java.util.Scanner;

public class PrintVowels {

    private String text;

    public PrintVowels() {
        text = "";
    }

    public PrintVowels(String text) {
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

    public String findVowels() {
        String vowels = "aeiouAEIOU";
        String found = "";
        if (text == null) {
            return found;
        }
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (vowels.indexOf(ch) != -1) {
                found = found + ch;
            }
        }
        return found;
    }

    public void showVowels(String heading) {
        if (text == null || text.isEmpty()) {
            System.out.println(heading + "none, the string is empty.");
            System.out.println();
            return;
        }
        String found = findVowels();
        if (found.isEmpty()) {
            System.out.println(heading + "none, the string has no vowels.");
        } else {
            System.out.println(heading + found);
        }
        System.out.println();
    }
}

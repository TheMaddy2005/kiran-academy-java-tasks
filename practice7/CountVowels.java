package practice7;

import java.util.Scanner;

public class CountVowels {

    private String text;

    public CountVowels() {
        text = "";
    }

    public CountVowels(String text) {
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

    public int countVowels() {
        String vowels = "aeiouAEIOU";
        int count = 0;
        if (text == null) {
            return count;
        }
        for (int i = 0; i < text.length(); i++) {
            if (vowels.indexOf(text.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }

    public void showCount(String heading) {
        System.out.println(heading + countVowels());
        System.out.println();
    }
}

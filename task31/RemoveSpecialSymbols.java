package task31;

import java.util.Scanner;

public class RemoveSpecialSymbols {

    private String text;

    public RemoveSpecialSymbols() {
        text = "";
    }

    public RemoveSpecialSymbols(String text) {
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

    public String removeSpecialSymbols() {
        String result = "";
        if (text == null) {
            return result;
        }
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            boolean isLetter = (ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z');
            boolean isDigit = ch >= '0' && ch <= '9';
            if (isLetter || isDigit || ch == ' ') {
                result = result + ch;
            }
        }
        return result;
    }

    public void showWithoutSymbols(String heading) {
        if (text == null || text.isEmpty()) {
            System.out.println(heading + "none, the string is empty.");
            System.out.println();
            return;
        }
        System.out.println(heading + removeSpecialSymbols());
        System.out.println();
    }
}

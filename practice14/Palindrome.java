package practice14;

import java.util.Scanner;

public class Palindrome {

    private String text;

    public Palindrome() {
        text = "";
    }

    public Palindrome(String text) {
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

    public boolean isPalindrome() {
        String cleaned = cleanText();
        if (cleaned.isEmpty()) {
            return false;
        }
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public void showResult(String heading) {
        if (text == null || text.isEmpty()) {
            System.out.println(heading + "cannot check, the string is empty.");
            System.out.println();
            return;
        }
        if (cleanText().isEmpty()) {
            System.out.println(heading + "cannot check, the string has no letters or digits.");
            System.out.println();
            return;
        }
        if (isPalindrome()) {
            System.out.println(heading + "palindrome");
        } else {
            System.out.println(heading + "not a palindrome");
        }
        System.out.println();
    }

    private String cleanText() {
        StringBuilder cleaned = new StringBuilder();
        if (text == null) {
            return "";
        }
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
            }
            boolean isLetter = ch >= 'a' && ch <= 'z';
            boolean isDigit = ch >= '0' && ch <= '9';
            if (isLetter || isDigit) {
                cleaned.append(ch);
            }
        }
        return cleaned.toString();
    }
}

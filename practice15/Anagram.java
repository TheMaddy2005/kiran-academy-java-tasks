package practice15;

import java.util.Scanner;

public class Anagram {

    private String firstText;
    private String secondText;

    public Anagram() {
        firstText = "";
        secondText = "";
    }

    public Anagram(String firstText, String secondText) {
        this.firstText = firstText;
        this.secondText = secondText;
    }

    public String getFirstText() {
        return firstText;
    }

    public void setFirstText(String firstText) {
        this.firstText = firstText;
    }

    public String getSecondText() {
        return secondText;
    }

    public void setSecondText(String secondText) {
        this.secondText = secondText;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter the first string: ");
        setFirstText(sc.nextLine());
        System.out.print("Enter the second string: ");
        setSecondText(sc.nextLine());
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("First string  : " + firstText);
        System.out.println("Second string : " + secondText);
        System.out.println();
    }

    public boolean isAnagram() {
        String first = lettersOnly(firstText);
        String second = lettersOnly(secondText);
        if (first.isEmpty() || second.isEmpty() || first.length() != second.length()) {
            return false;
        }
        int[] counts = new int[26];
        for (int i = 0; i < first.length(); i++) {
            counts[first.charAt(i) - 'a']++;
        }
        for (int i = 0; i < second.length(); i++) {
            counts[second.charAt(i) - 'a']--;
        }
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public void showResult(String heading) {
        if (lettersOnly(firstText).isEmpty() || lettersOnly(secondText).isEmpty()) {
            System.out.println(heading + "cannot check, one of the strings is empty.");
            System.out.println();
            return;
        }
        if (isAnagram()) {
            System.out.println(heading + "anagram");
        } else {
            System.out.println(heading + "not an anagram");
        }
        System.out.println();
    }

    private String lettersOnly(String value) {
        String result = "";
        if (value == null) {
            return result;
        }
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
            }
            if (ch >= 'a' && ch <= 'z') {
                result = result + ch;
            }
        }
        return result;
    }
}

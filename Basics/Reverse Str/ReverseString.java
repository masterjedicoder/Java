package Basics;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter the message that you would like to reverse:");
        String input = scan.nextLine();

        String r = reverse(input);
        System.out.println(r);

        scan.close();
    }

    public static String reverse(String s) {
        char[] letters = new char[s.length()];

        int letterIndex = 0;
        for(int i = s.length() - 1; i >= 0; i--) {
            letters[letterIndex] = s.charAt(i);
            letterIndex++;
        }

        String reverse = "";
        for(int i = 0; i < s.length(); i++) {
            reverse = reverse + letters[i];
        }

        return reverse;
    }
}
package Basics.Encryption;

import java.util.Scanner;

public class Encrypt {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter your secret messege for encryption");
        String input = scan.nextLine();

        int key = -6;

        String text = input;
        
        //System.out.println(text);
        System.out.println("The Encrypted message is:");
        
        char[] chars = text.toCharArray();

        for(char c : chars) {
            c += key;
            System.out.print(c);
        }

        scan.close();
    }
}

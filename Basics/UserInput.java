package Basics;

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("hello please eneter something:");
        String input = scan.nextLine();

        System.out.println(input);

        scan.close();
    } 
}

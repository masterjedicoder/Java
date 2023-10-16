package Basics.Quiz;

import java.util.Scanner;

public class MultipleChoice {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String[] answers = {"c", "b", "c"};
        String[] responses = {"", "", ""};


        System.out.println("");

        System.out.println("What is 2 + 2?");
        System.out.println("a) 2");
        System.out.println("b) 0");
        System.out.println("c) 4");
        System.out.println("d) 8");

        System.out.println("");

        System.out.println("What is the Capital is Korea?");
        System.out.println("a) Incheon");
        System.out.println("b) Seoul");
        System.out.println("c) Daegu");
        System.out.println("d) Busan");

        System.out.println("");

        System.out.println("What is the Biggest Country in the World");
        System.out.println("a) China");
        System.out.println("b) Asia");
        System.out.println("c) Russia");
        System.out.println("d) USA");


        responses[0] = scan.next();
        responses[1] = scan.next();
        responses[2] = scan.next();

        scan.close();

        int score = 0;

        for(int i = 0; i < 3; i++) {
            if(responses[i].equalsIgnoreCase(answers[i])) {
                score++;
            }
        }

        System.out.println("Score: " + score + " / 3");

    }
}

package Basics.Factorials;

import java.util.Scanner;

public class Factorials {

    public static void main(String[] args) {
        int a;
        
        try (Scanner myObj = new Scanner(System.in)) {
            System.out.println("Type the factorial: ");
            a = myObj.nextInt();
            System.out.println(factorial(a));
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static int factorial(int n) {

        if(n==1) {

            return 1;

        } else {

            return n * factorial(n - 1);

        }
    }

}
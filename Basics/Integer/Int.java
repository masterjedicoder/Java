package Basics.Integer;
import java.util.Scanner;

public class Int {

    public static void main(String[] args) {
        int a, b, c;

        try (Scanner myObj = new Scanner(System.in)) {
            System.out.println("Type the first number: ");
            a = myObj.nextInt();

            System.out.println("Type the second number: ");
            b = myObj.nextInt();
        }
        c = a + b;

        System.out.println("The sum is: " + c);

}

}
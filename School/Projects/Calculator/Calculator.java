package School.Projects.Calculator;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a, b;

        System.out.print("Write the first integer: ");
        a = scanner.nextInt();
        System.out.print("Write the second integer: ");
        b = scanner.nextInt();

        scanner.close();

        System.out.printf("%d + %d = %d \n", a, b, a+b);
        System.out.println(String.format("%d - %d = %d", a, b, a-b));
        System.out.printf("%d * %d = %d \n", a, b, a*b);
        System.out.println(String.format("%d / %d = %d", a, b, a/b));

        

    }
}

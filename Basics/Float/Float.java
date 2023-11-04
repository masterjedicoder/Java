package Basics.Float;
import java.util.Scanner;

public class Float {

    public static void main(String[] args) {
        float a, b, c;

        try (Scanner myObj = new Scanner(System.in)) {
            System.out.println("Type the first number: ");
            a = myObj.nextFloat();

            System.out.println("Type the second number: ");
            b = myObj.nextFloat();
            c = a + b;
    
            System.out.println("The sum is: " + c);
        }catch(Exception ex){
            System.out.println(ex);
        }

}

}
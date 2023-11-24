package School.Projects.Formatting_Phone_Numbers;

import java.util.Scanner;

public class num {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String num;

        System.out.print("PLease input 10 digits; no spaces: ");
        num = scan.nextLine();

        scan.close();

        String a = num.substring(0, 3); // First three digits
        String b = num.substring(3, 6); // Next three digits
        String c = num.substring(6);    // Last four digits

        System.out.printf("The Phone Number is: (%s) %s-%s", a, b, c);


    }
}

package School.Projects.Change_Calculating_Cashier;

import java.util.Scanner;

public class change {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Total Price: ");
        double price = scan.nextDouble();
        System.out.print("Amount Given: ");
        double amt = scan.nextDouble();

        scan.close();

        double change = amt - price;

        double hund = Math.floor(change / 100.00);
        change -= hund * 100.00;

        double fifty = Math.floor(change / 50.00);
        change -= fifty * 50.00;

        double twenty = Math.floor(change / 20.00);
        change -= twenty * 20.00;

        double ten = Math.floor(change / 10.00);
        change -= ten * 10.00;

        double five = Math.floor(change / 5.00);
        change -= five * 5.00;

        double dol = Math.floor(change / 1.00);
        change -= dol * 1.00;

        double quart = Math.floor(change / 0.25);
        change -= quart * 0.25;

        double dime = Math.floor(change / 0.10);
        change -= dime * 0.10;

        double nick = Math.floor(change / 0.05);
        change -= nick * 0.05;

        double pennies = Math.round(change / 0.01);

        System.out.printf("Your Change is: $%.2f\n", amt - price);
        System.out.printf("Hundred Dollars: %.0f\n", hund);
        System.out.printf("Fifty Dollars: %.0f\n", fifty);
        System.out.printf("Twenty Dollars: %.0f\n", twenty);
        System.out.printf("Ten Dollars: %.0f\n", ten);
        System.out.printf("Five Dollars: %.0f\n", five);
        System.out.printf("One Dollar: %.0f\n", dol);
        System.out.printf("Quarters: %.0f\n", quart);
        System.out.printf("Dimes: %.0f\n", dime);
        System.out.printf("Nickels: %.0f\n", nick);
        System.out.printf("Pennies: %.0f\n", pennies);
    }
}

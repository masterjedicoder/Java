package School.Projects.OOP_Menu;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private String name;
    private double price;

    public Main(String initName, double initPrice) {
        this.name = initName;
        this.price = initPrice;
    }

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public String toString() {
        return String.format("%s $%.2f", this.name, this.price);
    }

    public static void main(String[] args) {
        ArrayList<Main> menu = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.println("Enter the name of the menu item:");
            String itemName = scanner.nextLine();
            System.out.println("Enter the price of the menu item:");
            double itemPrice = scanner.nextDouble();
            scanner.nextLine(); // consume newline left-over
            Main menuItem = new Main(itemName, itemPrice);
            menu.add(menuItem);
        }

        for (Main item : menu) {
            System.out.println(item);
        }

        ArrayList<Main> order = new ArrayList<>();
        double subtotal = 0.0;

        System.out.println("Enter an item for your order (or 'done' to finish):");
        String orderItemName = scanner.nextLine();

        while (!orderItemName.equals("done")) {
            System.out.println("Enter the quantity of the item:");
            int quantity = scanner.nextInt();
            scanner.nextLine(); // consume newline left-over

            for (Main item : menu) {
                if (item.getName().equals(orderItemName)) {
                    subtotal += item.getPrice() * quantity;
                    for (int i = 0; i < quantity; i++) {
                        order.add(item);
                    }
                    break;
                }
            }

            System.out.println("Enter another item for your order (or 'done' to finish):");
            orderItemName = scanner.nextLine();
        }

        double tax = subtotal * 0.08625;
        double total = subtotal + tax;

        System.out.printf("Subtotal: $%.2f\n", subtotal);
        System.out.printf("Tax: $%.2f\n", tax);
        System.out.printf("Total: $%.2f\n", total);

        scanner.close();
    }
}


import java.util.Scanner;

public class Progect02 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("---Welcome to Salahuddin Shop---");

        System.out.print("How many items do you want to purchase? ");
        int itemcount = input.nextInt();
        input.nextLine();

        if (itemcount > 5) {
            System.out.println("Maximum 5 items allowed.");
            itemcount = 5;
        }

        String[] productName = new String[itemcount];
        double[] prices = new double[itemcount];
        int[] quantities = new int[itemcount];

        double subtotal = 0;

        for (int i = 0; i < itemcount; i++) {

            System.out.println("\nEnter your Product " + (i + 1) + " details");

            System.out.print("Enter product Name: ");
            productName[i] = input.nextLine();

            System.out.print("Enter Price: ");
            prices[i] = input.nextDouble();
            input.nextLine();

            if (prices[i] <= 0) {
                System.out.println("Invalid price! Skipping this item.");
                continue;
            }

            System.out.print("Enter Quantity: ");
            quantities[i] = input.nextInt();
            input.nextLine();

            if (quantities[i] <= 0) {
                System.out.println("Invalid quantity!");
                continue;
            }

            double itemTotal = prices[i] * quantities[i];
            subtotal += itemTotal;
        }

        double discount;

        if (subtotal > 100) {
            discount = subtotal * 0.20;
        } else if (subtotal > 50) {
            discount = subtotal * 0.10;
        } else {
            discount = subtotal * 0.05;
        }

        double deliveryFee = (subtotal < 50) ? 10 : 0;

        double finalTotal = subtotal - discount + deliveryFee;

        System.out.println("\n*****");
        System.out.println("---Final Receipt ---");

        for (int i = 0; i < itemcount; i++) {

            if (prices[i] > 0 && quantities[i] > 0) {

                double itemTotal = prices[i] * quantities[i];

                System.out.println(
                        "Item " + (i + 1) + ": "
                                + productName[i]
                                + " - "
                                + quantities[i]
                                + " X "
                                + prices[i]
                                + " = "
                                + itemTotal
                );
            }
        }

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount applied: " + discount);
        System.out.println("Delivery Fee: " + deliveryFee);
        System.out.println("Final Total: " + finalTotal);

        System.out.println("--------------------------");

        input.close();
    }
}
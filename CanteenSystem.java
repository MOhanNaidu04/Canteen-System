package com.codegnan.fundmentals;

import java.util.Scanner;

public class CanteenSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int TEA_PRICE = 10;
        final int COFFEE_PRICE = 15;
        final int SAMOSA_PRICE = 20;
        final double TAX_RATE = 0.05;

        int teaQty = 0, coffeeQty = 0, samosaQty = 0;

        while (true) {
            System.out.println("\n--- CANTEEN SYSTEM MENU ---");
            System.out.println("1. Order Items");
            System.out.println("2. View Bill");
            System.out.println("3. View Menu");
            System.out.println("4. Checkout and Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n-- Order Menu --");
                    System.out.println("1. Tea - ₹" + TEA_PRICE);
                    System.out.println("2. Coffee - ₹" + COFFEE_PRICE);
                    System.out.println("3. Samosa - ₹" + SAMOSA_PRICE);
                    System.out.print("Select item number to order: ");
                    int item = sc.nextInt();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();

                    if (qty <= 0) {
                        System.out.println("Invalid quantity. Must be greater than 0.");
                        break;
                    }

                    switch (item) {
                        case 1:
                            teaQty += qty;
                            System.out.println(qty + " Tea(s) added to order.");
                            break;
                        case 2:
                            coffeeQty += qty;
                            System.out.println(qty + " Coffee(s) added to order.");
                            break;
                        case 3:
                            samosaQty += qty;
                            System.out.println(qty + " Samosa(s) added to order.");
                            break;
                        default:
                            System.out.println("Invalid item number.");
                    }
                    break;

                case 2:
                    int teaTotal = teaQty * TEA_PRICE;
                    int coffeeTotal = coffeeQty * COFFEE_PRICE;
                    int samosaTotal = samosaQty * SAMOSA_PRICE;
                    int subtotal = teaTotal + coffeeTotal + samosaTotal;
                    double tax = subtotal * TAX_RATE;
                    double grandTotal = subtotal + tax;

                    System.out.println("\n-- Bill Summary --");
                    if (teaQty > 0) System.out.println("Tea x " + teaQty + " = ₹" + teaTotal);
                    if (coffeeQty > 0) System.out.println("Coffee x " + coffeeQty + " = ₹" + coffeeTotal);
                    if (samosaQty > 0) System.out.println("Samosa x " + samosaQty + " = ₹" + samosaTotal);
                    System.out.println("Subtotal: ₹" + subtotal);
                    System.out.println("Tax (5%): ₹" + String.format("%.2f", tax));
                    System.out.println("Grand Total: ₹" + String.format("%.2f", grandTotal));
                    break;

                case 3:
                    System.out.println("\n-- Available Items --");
                    System.out.println("1. Tea - ₹" + TEA_PRICE);
                    System.out.println("2. Coffee - ₹" + COFFEE_PRICE);
                    System.out.println("3. Samosa - ₹" + SAMOSA_PRICE);
                    break;

                case 4:
                    System.out.println("\nThank you for visiting the Canteen. Have a great day!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please select a valid option (1-4).");
            }
        }
    }
}

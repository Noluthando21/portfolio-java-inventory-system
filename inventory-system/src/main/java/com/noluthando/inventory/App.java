package com.noluthando.inventory;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    private static List<Product> inventory = new ArrayList<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nInventory System");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Exit");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                System.out.print("Product name: ");
                String name = scanner.nextLine();

                System.out.print("Quantity: ");
                String qtyText = scanner.nextLine();

                try {
                    int qty = Integer.parseInt(qtyText);
                    inventory.add(new Product(name, qty));
                    System.out.println("Product added.");
                } catch (NumberFormatException e) {
                    System.out.println("Quantity must be a whole number.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } else if (choice.equals("2")) {
                if (inventory.isEmpty()) {
                    System.out.println("No products yet.");
                } else {
                    for (Product p : inventory) {
                        System.out.println(p);
                    }
                }

            } else if (choice.equals("3")) {
                break;

            } else {
                System.out.println("Invalid option");
            }
        }

        scanner.close();
    }
}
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
            System.out.println("3. Add Stock");
            System.out.println("4. Remove Stock");
            System.out.println("5. Search Product");
            System.out.println("6. Exit");

            String choice = scanner.nextLine();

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

                for (int i = 0; i < inventory.size(); i++) {
                    System.out.println(i + ": " + inventory.get(i));
                }

            } else if (choice.equals("3")) {

                System.out.print("Product index: ");
                int index = Integer.parseInt(scanner.nextLine());

                System.out.print("Amount to add: ");
                int amount = Integer.parseInt(scanner.nextLine());

                inventory.get(index).addStock(amount);
                System.out.println("Stock updated.");

            }
            else if (choice.equals("4")) {

                System.out.print("Product index: ");
                int index = Integer.parseInt(scanner.nextLine());

                System.out.print("Amount to remove: ");
                int amount = Integer.parseInt(scanner.nextLine());

                inventory.get(index).removeStock(amount);
                System.out.println("Stock updated.");

            } } else if (choice.equals("5")) {

            System.out.print("Enter product name to search: ");
            String searchName = scanner.nextLine().trim().toLowerCase();

            boolean found = false;

            for (Product product : inventory) {
                if (product.getName().toLowerCase().contains(searchName)) {
                    System.out.println(product);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No matching product found.");
            }

        } else if (choice.equals("6")) {
            break;

            } else {
                System.out.println("Invalid option");
            }
        }

        scanner.close();
    }
}
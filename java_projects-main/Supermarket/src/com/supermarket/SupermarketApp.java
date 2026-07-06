package com.supermarket;

import java.io.*;
import java.util.Scanner;

public class SupermarketApp {
    private static final String FILE_NAME = "supermarket.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== SUPERMARKET MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Clear the buffer

            switch (choice) {
                case 1:
                    addProduct(scanner);
                    break;
                case 2:
                    displayProducts();
                    break;
                case 3:
                    System.out.println("Exiting system. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 3);

        scanner.close();
    }

    private static void addProduct(Scanner scanner) {
        System.out.println("\n--- Add New Product ---");
        System.out.print("Enter Product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();

        Product newProduct = new Product(id, name, price, quantity);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(newProduct.toString());
            writer.newLine();
            System.out.println("Product saved successfully to file!");
        } catch (IOException e) {
            System.out.println("Error saving product: " + e.getMessage());
        }
    }

    private static void displayProducts() {
        System.out.println("\n--- Available Products ---");
        File file = new File(FILE_NAME);

        if (!file.exists() || file.length() == 0) {
            System.out.println("No products found. Inventory file is empty.");
            return;
        }

        System.out.printf("%-10s %-20s %-10s %-10s\n", "ID", "Name", "Price", "Quantity");
        System.out.println("---------------------------------------------------------");

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                if (details.length == 4) {
                    System.out.printf("%-10s %-20s %-10s %-10s\n", details[0], details[1], details[2], details[3]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
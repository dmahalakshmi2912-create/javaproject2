package com.movie;

import java.io.*;
import java.util.Scanner;

public class MovieBookingApp {
    private static final String FILE_NAME = "movies.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Setup default movies if the file doesn't exist yet
        initializeMovieFile();

        int choice;
        do {
            System.out.println("\n===== MOVIE TICKET BOOKING SYSTEM =====");
            System.out.println("1. View Current Movies & Available Seats");
            System.out.println("2. Book Movie Tickets");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    displayMovies();
                    break;
                case 2:
                    bookTickets(scanner);
                    break;
                case 3:
                    System.out.println("Thank you for using the Movie Booking System!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (choice != 3);

        scanner.close();
    }

    // Pre-populates the text file with standard data if empty
    private static void initializeMovieFile() {
        File file = new File(FILE_NAME);
        if (!file.exists() || file.length() == 0) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
                writer.write("101,Inception,Sci-Fi,150.0,50\n");
                writer.write("102,The Dark Knight,Action,180.0,40\n");
                writer.write("103,Interstellar,Sci-Fi,200.0,30\n");
            } catch (IOException e) {
                System.out.println("Error initializing movie data: " + e.getMessage());
            }
        }
    }

    // Reads the file line-by-line and prints current inventory
    private static void displayMovies() {
        System.out.println("\n--- Live Movie Shows ---");
        System.out.printf("%-10s %-20s %-15s %-10s %-15s\n", "ID", "Title", "Genre", "Price", "Available Seats");
        System.out.println("------------------------------------------------------------------------");

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    System.out.printf("%-10s %-20s %-15s %-10s %-15s\n", data[0], data[1], data[2], data[3], data[4]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading movies: " + e.getMessage());
        }
    }

    // Updates the seat count by rewriting lines to a temporary file
    private static void bookTickets(Scanner scanner) {
        System.out.println("\n--- Ticket Booking ---");
        System.out.print("Enter Movie ID you want to book: ");
        int selectedId = scanner.nextInt();
        System.out.print("Enter number of tickets: ");
        int seatsToBook = scanner.nextInt();

        File originalFile = new File(FILE_NAME);
        File tempFile = new File("temp_movies.txt");

        boolean bookingSuccess = false;
        double totalCost = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(originalFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);

                if (id == selectedId) {
                    String title = data[1];
                    String genre = data[2];
                    double price = Double.parseDouble(data[3]);
                    int currentSeats = Integer.parseInt(data[4]);

                    if (currentSeats >= seatsToBook) {
                        int updatedSeats = currentSeats - seatsToBook;
                        totalCost = seatsToBook * price;
                        // Write updated line
                        writer.write(id + "," + title + "," + genre + "," + price + "," + updatedSeats + "\n");
                        bookingSuccess = true;
                    } else {
                        System.out.println("Booking Failed! Only " + currentSeats + " seats left.");
                        writer.write(line + "\n"); // Keep original line intact
                    }
                } else {
                    writer.write(line + "\n"); // Keep unchanged line
                }
            }
        } catch (IOException e) {
            System.out.println("Processing error: " + e.getMessage());
        }

        // Replace original database file with the updated temporary file
        if (originalFile.delete()) {
            tempFile.renameTo(originalFile);
        }

        if (bookingSuccess) {
            System.out.println("\n🎉 Tickets Booked Successfully!");
            System.out.println("Total Amount to pay: Rs. " + totalCost);
        }
    }
}
package com.movie;

public class Movie {
    private int id;
    private String title;
    private String genre;
    private double price;
    private int availableSeats;

    public Movie(int id, String title, String genre, double price, int availableSeats) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.price = price;
        this.availableSeats = availableSeats;
    }

    // Convert object data into a comma-separated line for file storage
    @Override
    public String toString() {
        return id + "," + title + "," + genre + "," + price + "," + availableSeats;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public double getPrice() { return price; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
}
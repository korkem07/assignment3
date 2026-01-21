package org.example;

public class Book {
    private int id;
    private String title;
    private String author;
    private String category;
    private double price;

    public Book(int id, String title, String author, String category, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getTitle() {
        return title;
    }
}

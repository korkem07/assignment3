package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        BookController controller = new BookController();

        Book b1 = new Book(1, "1984", "George Orwell", "Novel", 20);
        Book b2 = new Book(2, "Clean Code", "Robert Martin", "Programming", 30);

        List<Book> books = List.of(b1, b2);

        double total = controller.calculateTotalPrice(books);
        System.out.println("Total price: " + total);
    }
}

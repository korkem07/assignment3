package org.example;

import java.util.List;

public class BookController {

    public double calculateTotalPrice(List<Book> books) {
        double total = 0;
        for (Book b : books) {
            total += b.getPrice();
        }
        return total;
    }
}

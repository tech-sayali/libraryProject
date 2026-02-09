package com.project.controller;

import com.project.model.Book;
import java.util.ArrayList;
import java.util.List;

public class AdminBookStore {

    public static List<Book> books = new ArrayList<>();

    static {
        books.add(new Book(1L, "Fulpakharu", 399, "fulpakharu.jpeg", "AVAILABLE"));
        books.add(new Book(2L, "History of India", 999, "history.jpeg", "ISSUED"));
        books.add(new Book(3L, "Programming With JAVA", 690, "java programing.jpg", "AVAILABLE"));
        books.add(new Book(4L, "History Of Rajasthan", 499, "history of rajasthan.jpeg","ISSUES"));
        books.add(new Book(5L, "Programming With JAVA", 690, "java programing.jpg","ISSUES"));
        books.add(new Book(6L, "Pari Katha", 550, "pari katha.jpeg","ISSUES"));
        books.add(new Book(7L, "Programming In Python", 360, "programing in python.jpeg","ISSUES"));
        books.add(new Book(8L, "Ran Fule", 630, "ran phule.jpeg","ISSUES"));
        books.add(new Book(9L, "Madhura's Recipe", 459, "recepie2.jpeg","ISSUES"));
        books.add(new Book(10L, "SHIVAJI- The Grand Rebel", 499, "shivaji the grand rebel.jpg","ISSUES"));
        books.add(new Book(11L, "Suruchi", 499, "suruchi.jpeg","ISSUES"));
        books.add(new Book(12L, "The Magic", 499, "the magic.jpg","ISSUES"));
    }

    public static Book getBookById(Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}

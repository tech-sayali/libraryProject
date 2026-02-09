package com.project.service;

import com.project.model.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    public List<Book> getAllBooks() {
        return List.of(
                new Book(1L,"Fulpakharu", 399, "fulpakharu.jpeg"),
                new Book(2L,"History of India", 999, "history.jpeg"),
                new Book(3L,"Ice-Cream Recipe Book", 599, "icecream.jpeg"),
                new Book(4L,"History Of Rajasthan", 499, "history of rajasthan.jpeg"),
                new Book(5L,"Programming With JAVA", 690, "java programing.jpg"),
                new Book(6L,"Pari Katha", 550, "pari katha.jpeg"),
                new Book(7L,"Programming In Python", 360, "programing in python.jpeg"),
                new Book(8L,"Ran Fule", 630, "ran phule.jpeg"),
                new Book(9L,"Madhura's Recipe", 459, "recepie2.jpeg"),
                new Book(10L,"SHIVAJI- The Grand Rebel", 499, "shivaji the grand rebel.jpg"),
                new Book(11L,"Suruchi", 499, "suruchi.jpeg"),
                new Book(12L,"The Magic", 499, "the magic.jpg")
        );
    }
}


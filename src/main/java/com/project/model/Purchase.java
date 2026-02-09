package com.project.model;

import java.time.LocalDateTime;

public class Purchase {

    private String userEmail;
    private String bookTitle;
    private double price;
    private LocalDateTime purchaseTime;

    public Purchase(String userEmail, String bookTitle, double price) {
        this.userEmail = userEmail;
        this.bookTitle = bookTitle;
        this.price = price;
        this.purchaseTime = LocalDateTime.now();
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public double getPrice() {
        return price;
    }

    public LocalDateTime getPurchaseTime() {
        return purchaseTime;
    }
}

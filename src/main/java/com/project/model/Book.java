package com.project.model;


public class Book {

    private Long id;
    private String title;
    private double price;
    private String image;
    private String status; // ADMIN ONLY



    public Book() {}

    // for simple usage
    public Book(String title, double price, String image) {
        this.title = title;
        this.price = price;
        this.image = image;
    }


    // ✅ REQUIRED for buy/payment flow
    public Book(Long id, String title, double price, String image) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.image = image;
    }

    public Book(Long id, String title, double price, String image, String status) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.image = image;
        this.status = status;
    }


    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public String getImage() {
        return image;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


}

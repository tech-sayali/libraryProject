package com.project.model;

public class AdminBook {

    private Long id;
    private String title;
    private double price;
    private String image;
    private String status;

    public AdminBook(Long id, String title, double price, String image, String status) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.image = image;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public String getImage() { return image; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }
}

package com.project.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userEmail;

    private Long bookId;
    private String bookTitle;
    private double price;

    private String status; // PAID
}

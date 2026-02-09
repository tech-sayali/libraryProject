package com.project.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String status; // PLACED, SHIPPED, DELIVERED

    @ManyToOne
    private User user;

    @Column(name = "book_id")
    private Long bookId;

}


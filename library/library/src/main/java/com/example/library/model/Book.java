package com.example.library.model;

import jakarta.persistence.*;

@Entity

public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    private String title;
    private int stock;
}





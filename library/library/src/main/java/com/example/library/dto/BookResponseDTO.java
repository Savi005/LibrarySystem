package com.example.library.dto;

public class BookResponseDTO {
    
    private long id;
    private String title;
    private int stock;

    public BookResponseDTO(long id, String title, int stock) {
        this.id = id;
        this.title = title;
        this.stock = stock;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getStock(){
        return stock;
    }
}
package com.example.library.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class BookRequestDTO{

    @NotBlank(message = "Title cannot be empty")
    private String title;

    @Min(value = 0, message = "Value cannot be negetive")
    private int stock;

    public String getTitle(){
        return title;
    }
    
    public int getStock(){
        return stock;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setStock(int stock){
        this.stock = stock;
    }
}
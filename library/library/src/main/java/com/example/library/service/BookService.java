package com.example.library.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.example.library.repository.BookRepository;
import com.example.library.model.Book;


@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }
}

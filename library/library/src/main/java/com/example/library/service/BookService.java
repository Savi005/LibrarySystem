package com.example.library.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

import javax.management.RuntimeErrorException;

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
    //in this method it creates an objcet affliated with "Book" class and save the object call "book" afer that it saves the data to repo 
    public Book createBook(Book book){
        return bookRepository.save(book);
    }
      @Transactional
    public Book borrowBook(long bookId){
        Book book = bookRepository.findById(bookId).orElseThrow(()-> new RuntimeException("Book not found"));

        if(book.getStock()<=0){
            throw new RuntimeException("Not enough stock");
        }
        book.setStock(book.getStock()-1);

        return bookRepository.save(book);
    }

    

}   





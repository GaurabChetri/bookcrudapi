package com.minorpro.bookcrudapi.books.controller;

import com.minorpro.bookcrudapi.books.entity.Book;
import com.minorpro.bookcrudapi.books.service.BookService;
import lombok.RequiredArgsConstructor;

import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.minorpro.bookcrudapi.books.dto.BookRequest;
import jakarta.validation.Valid;

import com.minorpro.bookcrudapi.books.dto.BookUpdateRequest;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }
    
    @PostMapping
    public Book createBook(@Valid @RequestBody BookRequest request){
        return bookService.createBook(request);
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable @NonNull Long id){
        return bookService.getBookById(id);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable @NonNull Long id, @Valid @RequestBody BookRequest request){
        return bookService.updateBook(id,request);

    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
    }

    @PostMapping("/bulk")
    public List<Book> createBooks(@Valid @RequestBody List<BookRequest> requests){
        return bookService.createBooks(requests);
    }

    @PutMapping("/bulk")
    public List<Book> updateBook(@Valid @RequestBody List<BookUpdateRequest> requests){
        return bookService.updateBooks(requests);

    }

    @DeleteMapping("/bulk")
    public void deleteBooks(@RequestBody List<Long> ids){
        bookService.deleteBooks(ids);
    } 


}


package com.minorpro.bookcrudapi.books.service;

import com.minorpro.bookcrudapi.books.entity.Book;
import com.minorpro.bookcrudapi.books.repository.BookRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.minorpro.bookcrudapi.books.dto.BookRequest;

import com.minorpro.bookcrudapi.books.dto.BookUpdateRequest;


import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    
    private final BookRepository bookRepository;

    public List<Book>getAllBooks(){
        return bookRepository.findAll();
    }


    public Book createBook(BookRequest request){

        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setGenre(request.getGenre());
        book.setPrice(request.getPrice());

        return bookRepository.save(book);
    }

    public Book getBookById(@NonNull Long id){

        return bookRepository.findById(id).orElseThrow(() -> new RuntimeException("book not found"));
        
    }

    public Book updateBook(@NonNull Long id, BookRequest request){
        Book book = bookRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("book not found"));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setGenre(request.getGenre());
        book.setPrice(request.getPrice());

        return bookRepository.save(book);

    }

    public void deleteBook(Long id){

        Book book = bookRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("book not found"));

        bookRepository.delete(book);

    }

    public List<Book> createBooks(List<BookRequest> requests){  

        List<Book> books = requests.stream()
                .map(request ->{
                    Book book = new Book();
                    book.setTitle(request.getTitle());
                    book.setAuthor(request.getAuthor());
                    book.setGenre(request.getGenre());
                    book.setPrice(request.getPrice());

                    return book;


                })
                .toList();
        
        return bookRepository.saveAll(books);


    }

    public List<Book> updateBooks(List<BookUpdateRequest> requests){

                List<Book> updatedBooks = requests.stream()
                    .map(request ->{
                    Book book = bookRepository.findById(request.getId())
                    .orElseThrow(() -> new RuntimeException("book not found with id: " +request.getId()));
            
                    book.setTitle(request.getTitle());
                    book.setAuthor(request.getAuthor());
                    book.setGenre(request.getGenre());
                    book.setPrice(request.getPrice());

                    return book;
                })
                .toList();

        return bookRepository.saveAll(updatedBooks);

    }

    public void deleteBooks(List<Long> ids){
        List<Book> books = bookRepository.findAllById(ids);

        bookRepository.deleteAll(books);

    }

}

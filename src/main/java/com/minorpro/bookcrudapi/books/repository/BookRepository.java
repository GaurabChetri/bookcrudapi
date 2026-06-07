package com.minorpro.bookcrudapi.books.repository;

import com.minorpro.bookcrudapi.books.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
package com.minorpro.bookcrudapi.books.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class BookRequest {
    
    @NotBlank(message = "title is required")
    private String title;

    private String author;

    private String genre;

    @NotNull(message = "Price is required")
    private Double price;

}

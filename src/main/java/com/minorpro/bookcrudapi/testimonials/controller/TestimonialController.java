package com.minorpro.bookcrudapi.testimonials.controller;

import com.minorpro.bookcrudapi.books.dto.BookRequest;
import com.minorpro.bookcrudapi.books.entity.Book;
import com.minorpro.bookcrudapi.testimonials.dto.TestimonialRequest;
import com.minorpro.bookcrudapi.testimonials.dto.TestimonialUpdateRequest;
import com.minorpro.bookcrudapi.testimonials.service.TestimonialService;
import com.minorpro.bookcrudapi.testimonials.entity.Testimonial;
import com.minorpro.bookcrudapi.testimonials.repository.TestimonialRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;



@RestController
@RequestMapping("api/testimonials")
@RequiredArgsConstructor
public class TestimonialController {

    private final TestimonialService testimonialService;

    @PostMapping
    public ResponseEntity<Testimonial> createTestimonial(@Valid @RequestBody TestimonialRequest request){

        Testimonial testimonial = testimonialService.createTestimony(request);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(testimonial);
    }
    
    @GetMapping
    public ResponseEntity<List<Testimonial>> getAllTestimonials() {
        return ResponseEntity.ok(testimonialService.getAllTestimonials());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Testimonial> getTestimonialById(@PathVariable @NonNull Long id){
        return ResponseEntity.ok(testimonialService.getTestimonialById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Testimonial> updateTestimonial(@PathVariable @NonNull Long id, @Valid @RequestBody TestimonialUpdateRequest request){
        Testimonial testimonial = testimonialService.updateTestimonial(id,request);
        return ResponseEntity.ok(testimonial);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestimonial(@PathVariable Long id){
        testimonialService.deleteTestimonial(id);
        return ResponseEntity.noContent().build();
    }
}

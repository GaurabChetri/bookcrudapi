package com.minorpro.bookcrudapi.testimonials.service;


import com.minorpro.bookcrudapi.books.dto.BookRequest;
import com.minorpro.bookcrudapi.books.entity.Book;
import com.minorpro.bookcrudapi.shared.exception.ResourceNotFoundException;
import com.minorpro.bookcrudapi.testimonials.dto.TestimonialRequest;
import com.minorpro.bookcrudapi.testimonials.dto.TestimonialUpdateRequest;
import com.minorpro.bookcrudapi.testimonials.entity.Testimonial;
import com.minorpro.bookcrudapi.testimonials.repository.TestimonialRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import com.minorpro.bookcrudapi.shared.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TestimonialService {
    
    private final TestimonialRepository testimonialRepository;

    public List<Testimonial>getAllTestimonials(){
        return testimonialRepository.findAll();
    }

    public Testimonial createTestimony(TestimonialRequest request){

        Testimonial testimonial = new Testimonial();
        testimonial.setName(request.getName());
        testimonial.setComment(request.getComment());
        testimonial.setRating(request.getRating());
        
        return testimonialRepository.save(testimonial);
    }

    public Testimonial getTestimonialById(@NonNull Long id){

        return testimonialRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("testomonial not found"));
        
    }

    public Testimonial updateTestimonial(@NonNull Long id, TestimonialUpdateRequest request){
        Testimonial testimonial = testimonialRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("testimonial not found"));

        
        testimonial.setComment(request.getComment());
        testimonial.setRating(request.getRating());
        

        return testimonialRepository.save(testimonial);

    }

    public void deleteTestimonial(Long id) {

        Testimonial testimonial = testimonialRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Testimonial not found"));

        testimonialRepository.delete(testimonial);
    }
}

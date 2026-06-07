package com.minorpro.bookcrudapi.testimonials.repository;

import com.minorpro.bookcrudapi.testimonials.entity.Testimonial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestimonialRepository extends JpaRepository<Testimonial, Long> {
}

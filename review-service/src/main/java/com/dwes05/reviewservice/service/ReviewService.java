package com.dwes05.reviewservice.service;

import com.dwes05.reviewservice.model.Review;
import com.dwes05.reviewservice.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ReviewService {

    private final ReviewRepository repository;

    public ReviewService(ReviewRepository repository) {
        this.repository = repository;
    }

    public List<Review> findAll() {
        return repository.findAll();
    }

    public Review findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("No existe la valoración con id " + id));
    }

    public List<Review> findByProductId(Long productId) {
        return repository.findByProductId(productId);
    }

    public Review create(Review review) {
        review.setId(null);
        return repository.save(review);
    }

    public Review update(Long id, Review data) {
        Review review = findById(id);
        review.setProductId(data.getProductId());
        review.setUserName(data.getUserName());
        review.setComment(data.getComment());
        review.setRating(data.getRating());
        return repository.save(review);
    }

    public void delete(Long id) {
        Review review = findById(id);
        repository.delete(review);
    }
}

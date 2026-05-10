package com.dwes05.reviewservice.controller;

import com.dwes05.reviewservice.dto.ApiResponse;
import com.dwes05.reviewservice.model.Review;
import com.dwes05.reviewservice.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> index() {
        return ResponseEntity.ok(ApiResponse.ok("Valoraciones obtenidas correctamente", service.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> show(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Valoración obtenida correctamente", service.findById(id)));
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<ApiResponse<?>> byProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(ApiResponse.ok("Valoraciones del producto obtenidas correctamente", service.findByProductId(productId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<?>> store(@Valid @RequestBody Review review) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Valoración creada correctamente", service.create(review)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> update(@PathVariable Long id, @Valid @RequestBody Review review) {
        return ResponseEntity.ok(ApiResponse.ok("Valoración actualizada correctamente", service.update(id, review)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> destroy(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Valoración eliminada correctamente", null));
    }
}

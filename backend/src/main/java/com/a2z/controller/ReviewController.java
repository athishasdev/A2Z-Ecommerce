package com.a2z.controller;

import com.a2z.dto.ReviewRequest;
import com.a2z.model.Review;
import com.a2z.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Review>> getProductReviews(@PathVariable Long productId) {
        return ResponseEntity.ok(reviewService.getProductReviews(productId));
    }

    @PostMapping
    public ResponseEntity<Review> createReview(Authentication auth,
                                                @Valid @RequestBody ReviewRequest request) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(reviewService.createReview(userId, request));
    }
}

package com.a2z.service;

import com.a2z.dto.ReviewRequest;
import com.a2z.exception.BadRequestException;
import com.a2z.model.Product;
import com.a2z.model.Review;
import com.a2z.repository.ProductRepository;
import com.a2z.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;

    public List<Review> getProductReviews(Long productId) {
        return reviewRepository.findByProductIdOrderByCreatedAtDesc(productId);
    }

    @Transactional
    public Review createReview(Long userId, ReviewRequest request) {
        if (reviewRepository.existsByUserIdAndProductId(userId, request.getProductId())) {
            throw new BadRequestException("You have already reviewed this product");
        }

        Review review = Review.builder()
                .userId(userId)
                .productId(request.getProductId())
                .rating(request.getRating())
                .comment(request.getComment())
                .build();
        review = reviewRepository.save(review);

        // Update product rating and review count
        updateProductRating(request.getProductId());

        return review;
    }

    private void updateProductRating(Long productId) {
        Double avgRating = reviewRepository.getAverageRating(productId);
        Long count = reviewRepository.getReviewCount(productId);

        Product product = productRepository.findById(productId).orElse(null);
        if (product != null) {
            product.setRating(avgRating != null
                    ? BigDecimal.valueOf(avgRating).setScale(1, RoundingMode.HALF_UP)
                    : BigDecimal.ZERO);
            product.setReviewCount(count != null ? count.intValue() : 0);
            productRepository.save(product);
        }
    }
}

package com.sang.homestay.service;

import com.sang.homestay.entity.Review;
import java.util.List;

public interface ReviewService {
    Review addReview(String username, Long homestayId, Long bookingId, Integer rating, String comment);
    List<Review> getReviewsByHomestayId(Long homestayId);
    List<Review> getAllReviews();
    void deleteReview(Long id);
}

package com.sang.homestay.service.impl;

import com.sang.homestay.entity.Booking;
import com.sang.homestay.entity.Homestay;
import com.sang.homestay.entity.Review;
import com.sang.homestay.entity.User;
import com.sang.homestay.repository.HomestayRepository;
import com.sang.homestay.repository.ReviewRepository;
import com.sang.homestay.service.BookingService;
import com.sang.homestay.service.ReviewService;
import com.sang.homestay.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final HomestayRepository homestayRepository;
    private final UserService userService;
    private final BookingService bookingService;

    @Override
    @Transactional
    public Review addReview(String username, Long homestayId, Long bookingId, Integer rating, String comment) {
        User user = userService.findByUsername(username);
        Homestay homestay = homestayRepository.findById(homestayId)
                .orElseThrow(() -> new IllegalArgumentException("Homestay không tồn tại!"));

        Booking booking = null;
        if (bookingId != null) {
            booking = bookingService.getBookingById(bookingId);
        }

        Review review = Review.builder()
                .user(user)
                .homestay(homestay)
                .booking(booking)
                .rating(rating)
                .comment(comment)
                .build();

        Review saved = reviewRepository.save(review);

        // Recalculate Homestay average rating
        List<Review> reviews = reviewRepository.findByHomestayIdOrderByCreatedAtDesc(homestayId);
        double avg = reviews.stream().mapToInt(Review::getRating).average().orElse(5.0);
        homestay.setRatingAvg(Math.round(avg * 100.0) / 100.0);
        homestay.setReviewCount(reviews.size());
        homestayRepository.save(homestay);

        return saved;
    }

    @Override
    public List<Review> getReviewsByHomestayId(Long homestayId) {
        return reviewRepository.findByHomestayIdOrderByCreatedAtDesc(homestayId);
    }

    @Override
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    @Override
    @Transactional
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
}

package net.genai.ecommerce.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.genai.ecommerce.dto.ReviewDto;
import net.genai.ecommerce.model.Product;
import net.genai.ecommerce.model.Review;
import net.genai.ecommerce.model.User;
import net.genai.ecommerce.repository.ProductRepository;
import net.genai.ecommerce.repository.ReviewRepository;
import net.genai.ecommerce.repository.UserRepository;

@Service
public class ReviewService {
	@Autowired
	private ReviewRepository reviewRepository;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private UserRepository userRepository;

	public Review addOrUpdateReview(ReviewDto reviewDto) {
		Product product = productRepository.findById(reviewDto.getProductId())
				.orElseThrow(() -> new RuntimeException("Product not found"));

		User user = userRepository.findById(reviewDto.getUserId())
				.orElseThrow(() -> new RuntimeException("User not found"));
		Optional<Review> existingReview = reviewRepository.findByProductAndUser(product, user);
		Review review;
		if (existingReview.isPresent()) {
			review = existingReview.get();
			review.setRating(reviewDto.getRating());
			review.setReview(reviewDto.getReview());
			review.setUpdatedAt(LocalDateTime.now());
		} else {
			review = new Review();
			review.setUser(user);
			review.setProduct(product);
			review.setRating(reviewDto.getRating());
			review.setReview(reviewDto.getReview());
			review.setCreatedAt(LocalDateTime.now());
			review.setUpdatedAt(LocalDateTime.now());
		}
		reviewRepository.save(review);
		updateProductAverageRating(product);
		return review;
	}

	public void updateProductAverageRating(Product product) {
		List<Review> reviews = reviewRepository.findByProduct(product);
		double averageRating = reviews.stream().mapToDouble(Review::getRating).average().orElse(0.0);
		product.setAverageRating(averageRating);
		productRepository.save(product);
	}
}

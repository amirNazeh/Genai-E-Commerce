package net.genai.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.genai.ecommerce.dto.ReviewDto;
import net.genai.ecommerce.model.Review;
import net.genai.ecommerce.service.ReviewService;

@RestController
@RequestMapping("/ecommerce")
@CrossOrigin(origins = { "http://localhost:4200/", "http://localhost:4300/", "http://dashboard.genai-test.site",
"http://genai-test.site" })
public class ReviewController {
    @Autowired
    private ReviewService reviewService;

    @PostMapping("/addreview")
    public ResponseEntity<Review> addOrUpdateReview(
            @RequestBody ReviewDto reviewDto) {

        Review review = reviewService.addOrUpdateReview(reviewDto);
        return ResponseEntity.ok(review);
    }
}

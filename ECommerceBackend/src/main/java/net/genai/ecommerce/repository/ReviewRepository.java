package net.genai.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.genai.ecommerce.model.Product;
import net.genai.ecommerce.model.Review;
import net.genai.ecommerce.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReviewRepository extends JpaRepository<Review, UUID> {
    Optional<Review> findByProductAndUser(Product product, User user);

    List<Review> findByProduct(Product product);
}

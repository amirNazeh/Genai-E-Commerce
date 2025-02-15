package net.genai.ecommerce.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.genai.ecommerce.model.CartItem;
import net.genai.ecommerce.model.User;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, UUID> {
    public CartItem findByUser(User userId);
}

package net.genai.ecommerce.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.genai.ecommerce.model.Shipping;

@Repository
public interface ShippingRepository extends JpaRepository<Shipping, UUID> {
    boolean existsByName(String name);

}

package net.genai.ecommerce.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.genai.ecommerce.model.ProductColor;

@Repository
public interface ProductColorRepository extends JpaRepository<ProductColor, UUID> {

}

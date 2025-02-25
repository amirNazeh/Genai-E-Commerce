package net.genai.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.genai.ecommerce.model.Product;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    List<Product> findAllByCategories_CategoryId(UUID categoryId);

    boolean existsByCategories_CategoryId(UUID categoryId);

    boolean existsByTags_TagId(UUID tagId);

}

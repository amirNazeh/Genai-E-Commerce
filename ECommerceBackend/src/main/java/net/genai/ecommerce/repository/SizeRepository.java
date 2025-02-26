package net.genai.ecommerce.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.genai.ecommerce.model.Size;

@Repository
public interface SizeRepository extends JpaRepository<Size, UUID> {
    public boolean existsBySku(String sku);

    public Optional<Size> findBySku(String sku);
}

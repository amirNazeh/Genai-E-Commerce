package net.genai.ecommerce.repository;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import net.genai.ecommerce.model.MarketingIds;

public interface MarketingIdsRepository extends JpaRepository<MarketingIds,UUID> {
    Optional<MarketingIds> findByType(String type);
    boolean existsByType(String type);
    
}
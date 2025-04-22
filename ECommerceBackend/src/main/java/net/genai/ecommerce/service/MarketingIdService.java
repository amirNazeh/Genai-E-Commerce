package net.genai.ecommerce.service;
import  net.genai.ecommerce.model.MarketingIds;
import  net.genai.ecommerce.repository.MarketingIdsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class MarketingIdService {
    
    @Autowired
    private MarketingIdsRepository repository;

    public MarketingIds getTable() {
        return repository.findAll().stream().findFirst().orElseGet(() -> {
            MarketingIds newEntity = new MarketingIds();
            newEntity.setData(new java.util.HashMap<>());
            return repository.save(newEntity);
        });
    }

    public MarketingIds patch(Map<String, String> updates) {
        MarketingIds marketingId = getTable();
        marketingId.getData().putAll(updates);
        return repository.save(marketingId);
    }

}

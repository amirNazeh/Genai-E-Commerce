package net.genai.ecommerce.model;

import java.util.Map;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import net.genai.ecommerce.converter.HashMapConverter;

@Entity
public class MarketingIds {
    @Id
    @GeneratedValue
    private UUID id;

     @Column(name="data", columnDefinition = "json")
    @Convert(converter = HashMapConverter.class)
    private Map<String, String> data;


    public MarketingIds() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }


    public Map<String, String> getData() {
        return data;
    }

    public void setData(Map<String, String> data) {
        this.data = data;
    }
}

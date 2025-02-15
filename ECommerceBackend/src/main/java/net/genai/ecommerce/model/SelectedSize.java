package net.genai.ecommerce.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class SelectedSize {
    @Id
    @GeneratedValue
    private UUID selectedSizeId;
    private String size;

    public UUID getSelectedSizeId() {
        return selectedSizeId;
    }

    public void setSelectedSizeId(UUID selectedSizeId) {
        this.selectedSizeId = selectedSizeId;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

}

package net.genai.ecommerce.dto;

import java.util.List;
import java.util.UUID;

public class CartItemDto {
    private UUID userId;
    private List<UUID> productVariants;
    private int quantity;

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public List<UUID> getProductVariants() {
        return productVariants;
    }

    public void setProductVariants(List<UUID> productVariants) {
        this.productVariants = productVariants;
    }

    @Override
    public String toString() {
        return "CartItemDto [userId=" + userId + ", productVariants=" + productVariants + ", quantity=" + quantity
                + "]";
    }

}

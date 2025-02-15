package net.genai.ecommerce.response;

import java.util.UUID;

public class CartItemSizeResponse {
    private UUID cartItemId;
    private UUID userId;
    private int size;

    public CartItemSizeResponse(UUID cartItemId, UUID userId, int size) {
        this.cartItemId = cartItemId;
        this.userId = userId;
        this.size = size;
    }

    public UUID getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(UUID cartItemId) {
        this.cartItemId = cartItemId;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

}

package net.genai.ecommerce.model;

import java.util.List;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class CartItem {
    @Id
    @GeneratedValue
    private UUID cartItemId;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private int quantity = 1;
    @ManyToMany
    @JoinTable(name = "cartitem_productvariant", joinColumns = @JoinColumn(name = "cartitem_id"), inverseJoinColumns = @JoinColumn(name = "productvariant_id"))
    private List<ProductColor> productVariants;

    public UUID getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(UUID cartItemId) {
        this.cartItemId = cartItemId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public List<ProductColor> getProductVariants() {
        return productVariants;
    }

    public void setProductVariants(List<ProductColor> productVariants) {
        this.productVariants = productVariants;
    }

    @Override
    public String toString() {
        return "CartItem [cartItemId=" + cartItemId + ", quantity=" + quantity + ", productVariants=" + productVariants
                + "]";
    }

}

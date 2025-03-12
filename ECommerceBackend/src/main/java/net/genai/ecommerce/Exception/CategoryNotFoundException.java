package net.genai.ecommerce.Exception;

import java.util.UUID;

public class CategoryNotFoundException extends RuntimeException {
    private UUID categoryId;

    public CategoryNotFoundException(UUID categoryId) {
        super("Category with ID " + categoryId + " not found.");
        this.categoryId = categoryId;
    }

    public CategoryNotFoundException(String message) {
        super("Category with Name " + message + " not found.");
    }

    public UUID getCategoryId() {
        return categoryId;
    }
}

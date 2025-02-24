package net.genai.ecommerce.Exception;

public class CategoryDeletionException extends RuntimeException {
    public CategoryDeletionException() {
        super("Cannot delete category. It is associated with existing products.");
    }

}

package net.genai.ecommerce.Exception;

public class TagDeletionException extends RuntimeException {
    public TagDeletionException() {
        super("Cannot delete tag. It is associated with existing products.");
    }
}

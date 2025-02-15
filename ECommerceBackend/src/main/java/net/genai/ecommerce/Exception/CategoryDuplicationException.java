package net.genai.ecommerce.Exception;

public class CategoryDuplicationException extends RuntimeException {
    public CategoryDuplicationException() {
        super("Category is Duplicated");
    }
}

package net.genai.ecommerce.Exception;

public class TagDuplicationException extends RuntimeException {
    public TagDuplicationException() {
        super("Tag is Duplicated");
    }
}

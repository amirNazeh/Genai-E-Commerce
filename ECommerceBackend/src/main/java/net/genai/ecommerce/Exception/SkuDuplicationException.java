package net.genai.ecommerce.Exception;

public class SkuDuplicationException extends RuntimeException {
    public SkuDuplicationException() {
        super("Sku is Duplicated");
    }
}

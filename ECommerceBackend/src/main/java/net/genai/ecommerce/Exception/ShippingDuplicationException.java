package net.genai.ecommerce.Exception;

public class ShippingDuplicationException extends RuntimeException {
    public ShippingDuplicationException() {
        super("Shipping is Duplicated");
    }
}

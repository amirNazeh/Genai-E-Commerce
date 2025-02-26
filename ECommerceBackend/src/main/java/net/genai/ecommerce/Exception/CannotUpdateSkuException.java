package net.genai.ecommerce.Exception;

import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class CannotUpdateSkuException extends RuntimeException {
    public CannotUpdateSkuException() {
        super("You Can't Change Sku");
    }

}

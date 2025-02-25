package net.genai.ecommerce.Exception;

public class InvalidTimeRangeException extends RuntimeException {
    public InvalidTimeRangeException() {
        super("End date cannot be before start date.");
    }
}

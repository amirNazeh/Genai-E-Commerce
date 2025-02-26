package net.genai.ecommerce.Exception;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.hibernate.exception.GenericJDBCException;
import org.hibernate.exception.JDBCConnectionException;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<?> handleCategoryNotFoundException(CategoryNotFoundException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.NOT_FOUND.value());
        body.put("error", "Category Not Found");
        body.put("message", ex.getMessage());
        body.put("categoryId", ex.getCategoryId());

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<?> handleProductNotFoundException(ProductNotFoundException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.NOT_FOUND.value());
        body.put("error", "Product Not Found");
        body.put("message", ex.getMessage());
        // body.put("categoryId", ex.getCategoryId());

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TagNotFoundException.class)
    public ResponseEntity<?> handleTagNotFoundException(TagNotFoundException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.NOT_FOUND.value());
        body.put("error", "Tag Not Found");
        body.put("message", ex.getMessage());
        body.put("tagId", ex.getTagId());

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TagDuplicationException.class)
    public ResponseEntity<?> handleTagDuplicationException(TagDuplicationException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("errorCode", HttpStatus.BAD_REQUEST.value());
        body.put("errorMessage", "Tag Duplicated");
        body.put("message", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(SkuDuplicationException.class)
    public ResponseEntity<?> handleSkuDuplicationException(SkuDuplicationException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("errorCode", HttpStatus.BAD_REQUEST.value());
        body.put("errorMessage", "Sku Duplicated");
        body.put("message", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CategoryDuplicationException.class)
    public ResponseEntity<?> handleCategoryDuplicationException(CategoryDuplicationException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("errorCode", HttpStatus.BAD_REQUEST.value());
        body.put("errorMessage", "Category Duplicated");
        body.put("message", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ShippingDuplicationException.class)
    public ResponseEntity<?> handleShippingDuplicationException(ShippingDuplicationException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("errorCode", HttpStatus.BAD_REQUEST.value());
        body.put("errorMessage", "Shipping Duplicated");
        body.put("message", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(JDBCConnectionException.class)
    public ResponseEntity<?> handleJDBCConnectionException(JDBCConnectionException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("errorCode", HttpStatus.INTERNAL_SERVER_ERROR.value());
        body.put("errorMessage", "Database connection failed. Please check your credentials.");
        body.put("details", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<String> handleDataAccessException(DataAccessException ex) {
        // Log the error for debugging
        // logger.error("Database error: ", ex);

        // Return a user-friendly message
        String errorMessage = "A database error occurred. Please try again later.";
        return new ResponseEntity<>(errorMessage, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(CategoryDeletionException.class)
    public ResponseEntity<?> handleCategoryDeletionException(CategoryDeletionException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("errorCode", HttpStatus.BAD_REQUEST.value());
        body.put("errorMessage", " Cannot delete category. It is associated with existing products.");
        body.put("message", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TagDeletionException.class)
    public ResponseEntity<?> handleTagDeletionException(TagDeletionException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("errorCode", HttpStatus.BAD_REQUEST.value());
        body.put("errorMessage", " Cannot delete tag. It is associated with existing products.");
        body.put("message", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidTimeRangeException.class)
    public ResponseEntity<?> handleInvalidTimeRangeException(InvalidTimeRangeException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("errorCode", HttpStatus.BAD_REQUEST.value());
        body.put("errorMessage", "End date cannot be before start date.");
        body.put("message", ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CannotUpdateSkuException.class)
    public ResponseEntity<?> handleCannotUpdateSkuException(CannotUpdateSkuException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("errorCode", HttpStatus.BAD_REQUEST.value());
        body.put("errorMessage", "You Can't Change Sku");
        body.put("message", ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(GenericJDBCException.class)
    public ResponseEntity<?> handleGenericJDBCException(GenericJDBCException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("errorCode", HttpStatus.BAD_REQUEST.value());
        body.put("errorMessage", "Database connection failed. Please check your credentials.");
        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(SQLException.class)
    public ResponseEntity<String> handleSQLException(SQLException ex) {
        // Log the exception if needed
        System.out.println("SQL Error: " + ex.getMessage());

        // Return a custom message
        return new ResponseEntity<>("Check your database connection and credentials.",
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

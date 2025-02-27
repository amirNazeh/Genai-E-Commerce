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

import net.genai.ecommerce.response.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<?> handleCategoryNotFoundException(CategoryNotFoundException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "001");

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<?> handleProductNotFoundException(ProductNotFoundException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "002");

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TagNotFoundException.class)
    public ResponseEntity<?> handleTagNotFoundException(TagNotFoundException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "003");

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TagDuplicationException.class)
    public ResponseEntity<?> handleTagDuplicationException(TagDuplicationException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "004");

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(SkuDuplicationException.class)
    public ResponseEntity<?> handleSkuDuplicationException(SkuDuplicationException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "005");

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CategoryDuplicationException.class)
    public ResponseEntity<?> handleCategoryDuplicationException(CategoryDuplicationException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "006");

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ShippingDuplicationException.class)
    public ResponseEntity<?> handleShippingDuplicationException(ShippingDuplicationException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "007");

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(JDBCConnectionException.class)
    public ResponseEntity<?> handleJDBCConnectionException(JDBCConnectionException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "008");

        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(CategoryDeletionException.class)
    public ResponseEntity<?> handleCategoryDeletionException(CategoryDeletionException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "009");

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TagDeletionException.class)
    public ResponseEntity<?> handleTagDeletionException(TagDeletionException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "010");

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidTimeRangeException.class)
    public ResponseEntity<?> handleInvalidTimeRangeException(InvalidTimeRangeException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "011");

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CannotUpdateSkuException.class)
    public ResponseEntity<?> handleCannotUpdateSkuException(CannotUpdateSkuException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), "012");
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

}

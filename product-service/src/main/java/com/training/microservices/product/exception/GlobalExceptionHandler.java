package com.training.microservices.product.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.training.microservices.product.dto.ErrorResponse;
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Customer Not Found
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            ProductNotFoundException ex) {

        ErrorResponse error = new ErrorResponse(
                ex.getMessage(),
                404,
                LocalDateTime.now()
        );

        return new ResponseEntity<>(
                error, HttpStatus.NOT_FOUND
        );
    }


    // Duplicate Customer
    @ExceptionHandler(DuplicateProductException.class)
    public ResponseEntity<ErrorResponse> handleDuplicate(
            DuplicateProductException ex) {

        ErrorResponse error = new ErrorResponse(
                ex.getMessage(),
                400,
                LocalDateTime.now()
        );

        return new ResponseEntity<>(
                error, HttpStatus.BAD_REQUEST
        );
    }

    // Generic Exception (Fallback)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleAll(
            Exception ex) {

        ErrorResponse error = new ErrorResponse(
                "Internal Server Error",
                500,
                LocalDateTime.now()
        );

        return new ResponseEntity<>(
                error, HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
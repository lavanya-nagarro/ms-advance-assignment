package com.training.microservices.order.exception;

import com.training.microservices.order.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Customer Not Found
    @ExceptionHandler(CartNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            CartNotFoundException ex) {

        ErrorResponse error = new ErrorResponse(
                ex.getMessage(),
                404,
                LocalDateTime.now()
        );

        return new ResponseEntity<>(
                error, HttpStatus.NOT_FOUND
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
package com.hilaleyn.vocabulary_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleResourceNotFoundException(ResourceNotFoundException exception ){
        ErrorMessage errorMessage = new ErrorMessage(exception.getMessageType(), LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(errorMessage);
    }


    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<ErrorMessage> handleResourceAlreadyExistsException(ResourceAlreadyExistsException exception){
        ErrorMessage errorMessage = new ErrorMessage(exception.getMessageType(), LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorMessage);
    }
}

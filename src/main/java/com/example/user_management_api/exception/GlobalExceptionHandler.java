package com.example.user_management_api.exception;

import com.example.user_management_api.model.User;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> notFound (UserNotFoundException ex){
        ErrorResponse errorResponseObject = new ErrorResponse();
        errorResponseObject.setTimestamp(LocalDateTime.now().toString());
        errorResponseObject.setMessage(ex.getMessage());
        errorResponseObject.setStatus(HttpStatus.NOT_FOUND.value());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseObject);
    }
}

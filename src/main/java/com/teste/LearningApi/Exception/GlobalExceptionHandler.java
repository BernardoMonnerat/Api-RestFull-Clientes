package com.teste.LearningApi.Exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ClienteException.class)
    public ResponseEntity<String> handlerBadResquest(ClienteException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}

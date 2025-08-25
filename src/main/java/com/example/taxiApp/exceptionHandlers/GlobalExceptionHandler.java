package com.example.taxiApp.exceptionHandlers;

import jakarta.persistence.EntityNotFoundException;
import org.hibernate.annotations.NotFound;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> notFoundExceptionHandler (
            Exception e
    ){
        log.error("EntityNotFoundException", e);

        return ResponseEntity.status(404)
                .body(e.getMessage());
    }
}

package com.leadicon.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHanlder {


    @ExceptionHandler(UnsupportedRuleException.class)
    public ResponseEntity<String> handleResourceNotFound(UnsupportedRuleException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RuleSaveException.class)
    public ResponseEntity<String> handleRuleSaveException(RuleSaveException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericException(Exception ex) {
        return new ResponseEntity<>(
                "Internal server error",
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}

//package com.example.costumer_register_login.exceptions;
//
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//import org.springframework.dao.DataIntegrityViolationException;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    // Handles duplicate email or DB constraint errors
//    @ExceptionHandler(DataIntegrityViolationException.class)
//    public ResponseEntity<?> handleDataIntegrityError(DataIntegrityViolationException ex) {
//
//        return ResponseEntity
//                .status(HttpStatus.BAD_REQUEST)
//                .body("Error: Duplicate data or constraint violation - " + ex.getMessage());
//    }
//
//    // Handles all other runtime exceptions
//    @ExceptionHandler(RuntimeException.class)
//    public ResponseEntity<?> handleRuntimeError(RuntimeException ex) {
//
//        return ResponseEntity
//                .status(HttpStatus.INTERNAL_SERVER_ERROR)
//                .body("Something went wrong: " + ex.getMessage());
//    }
//
//    // Optional: handles any exception
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<?> handleGeneralError(Exception ex) {
//
//        return ResponseEntity
//                .status(HttpStatus.INTERNAL_SERVER_ERROR)
//                .body("Internal server error: " + ex.getMessage());
//    }
//}

package com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class PaientGlobalExceptionHandler {


        @ExceptionHandler(PatientResourceNotFoundException.class)
        public ResponseEntity<?> handleNotFound(PatientResourceNotFoundException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }

        @ExceptionHandler(SecurityException.class)
        public ResponseEntity<?> handleSecurity(SecurityException e) {
            return ResponseEntity.status(403).body(e.getMessage());
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<?> handleGeneric(Exception e) {
            return ResponseEntity.status(500).body("Internal Error: " + e.getMessage());
        }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationError(MethodArgumentNotValidException ex) {
        String errorMsg = ex.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        return new ResponseEntity<>(errorMsg, HttpStatus.BAD_REQUEST);
    }
    }


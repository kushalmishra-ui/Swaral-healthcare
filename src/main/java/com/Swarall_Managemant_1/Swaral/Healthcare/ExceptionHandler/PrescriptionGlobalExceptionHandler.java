package com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.Map;

@ControllerAdvice
public class PrescriptionGlobalExceptionHandler {



        @ExceptionHandler(PrescriptionResourceNotFoundException.class)
        public ResponseEntity<?> handleNotFound(PrescriptionResourceNotFoundException ex) {
            return new ResponseEntity<>(
                    Map.of("timestamp", LocalDateTime.now(), "message", ex.getMessage()),
                    HttpStatus.NOT_FOUND
            );
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<?> handleGeneral(Exception ex) {
            return new ResponseEntity<>(
                    Map.of("timestamp", LocalDateTime.now(), "message", "Internal server error"),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
}

package com.tienda.tienda_backend.util;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<JSONResponse> handleRuntimeException(RuntimeException ex) {

        JSONResponse response = new JSONResponse(
                ex.getMessage(),
                null,
                false
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<JSONResponse> handleIllegalArgumentException(IllegalArgumentException ex) {

        JSONResponse response = new JSONResponse(
                ex.getMessage(),
                null,
                false
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<JSONResponse> handleGeneralException(Exception ex) {

        JSONResponse response = new JSONResponse(
                "Ocurrió un error interno en el servidor",
                null,
                false
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
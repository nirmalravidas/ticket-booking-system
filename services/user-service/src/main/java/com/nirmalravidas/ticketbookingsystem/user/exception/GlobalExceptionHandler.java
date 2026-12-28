package com.nirmalravidas.ticketbookingsystem.user.exception;

import com.nirmalravidas.ticketbookingsystem.common.error.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleEmailAlreadyExists(EmailAlreadyExistsException exception, HttpServletRequest request){
        ErrorResponse errorResponse = ErrorResponse.of(
                exception.getErrorCode().getCode(),
                exception.getErrorCode().getMessage(),
                request.getRequestURI(),
                request.getHeader("X-Correlation-ID")
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException exception, HttpServletRequest request){
        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": "+error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ErrorResponse errorResponse = ErrorResponse.of(
                "COMMON_002",
                message,
                request.getRequestURI(),
                request.getHeader("X-Correlation-ID")
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);

    }
}

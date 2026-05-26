package com.example.session10_bai4.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // BUSINESS ERROR

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<?> handleBusiness(
            BusinessException e
    ) {

        log.warn(
                "Business Error: {}",
                e.getMessage()
        );

        Map<String, Object> response =
                new HashMap<>();

        response.put("status", 400);
        response.put("errorCode", "PROMO_INVALID");
        response.put("message", e.getMessage());

        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST
        );
    }

    // VALIDATION ERROR

    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    public ResponseEntity<?> handleValidation(
            MethodArgumentNotValidException e
    ) {

        Map<String, Object> response =
                new HashMap<>();

        response.put("status", 400);
        response.put("errorCode", "VALIDATION_ERROR");
        response.put(
                "message",
                e.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage()
        );

        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST
        );
    }

    // SYSTEM ERROR

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleSystem(
            Exception e
    ) {

        log.error(
                "System Error",
                e
        );

        Map<String, Object> response =
                new HashMap<>();

        response.put("status", 500);

        response.put(
                "message",
                "Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên"
        );

        return new ResponseEntity<>(
                response,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
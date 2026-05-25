package com.ex.bai4.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleBusiness(BusinessException e) {

        log.warn("Business Exception: {}", e.getMessage());

        Map<String, Object> response = new HashMap<>();

        response.put("status", 400);
        response.put("errorCode", "PROMO_INVALID");
        response.put("message", e.getMessage());
        response.put("timestamp", LocalDateTime.now());

        return response;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleValidation(
            MethodArgumentNotValidException e) {

        log.warn("Validation Error");

        Map<String, Object> response = new HashMap<>();

        response.put("status", 400);
        response.put("errorCode", "VALIDATION_ERROR");
        response.put(
                "message",
                e.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage()
        );

        response.put("timestamp", LocalDateTime.now());

        return response;
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> handleException(Exception e) {

        log.error("System Error", e);

        Map<String, Object> response = new HashMap<>();

        response.put("status", 500);
        response.put(
                "message",
                "Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên"
        );

        response.put("timestamp", LocalDateTime.now());

        return response;
    }
}

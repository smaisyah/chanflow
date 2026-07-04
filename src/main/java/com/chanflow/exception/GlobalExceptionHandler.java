package com.chanflow.exception;

import com.chanflow.common.ApiResponse;
import com.chanflow.common.ResponseCode;
import com.chanflow.common.ResponseMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Object>> handleBusinessException(BusinessException ex) {

        ApiResponse<Object> response = ApiResponse.builder()
                .error(true)
                .errorNum(ex.getErrorCode())
                .message(ex.getMessage())
                .data(null)
                .build();

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleException(Exception ex) {

        ApiResponse<Object> response = ApiResponse.builder()
                .error(true)
                .errorNum(ResponseCode.INTERNAL_SERVER_ERROR)
                .message(ResponseMessage.INTERNAL_SERVER_ERROR)
                .data(null)
                .build();

        ex.printStackTrace();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationException(
            MethodArgumentNotValidException ex){

        String message = ex.getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        ApiResponse<Object> response = ApiResponse.builder()
                .error(true)
                .errorNum(ResponseCode.VALIDATION_ERROR)
                .message(message)
                .data(null)
                .build();

        return ResponseEntity.badRequest().body(response);
    }

}
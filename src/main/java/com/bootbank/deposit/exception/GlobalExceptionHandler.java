package com.bootbank.deposit.exception;

import com.bootbank.deposit.dto.ErrorResponseDto;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.validation.ConstraintViolationException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

   @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponseDto> handleConstraintViolationEx(ConstraintViolationException e){
       ErrorResponseDto responseDto=ErrorResponseDto.builder()
               .timestamp(LocalDateTime.now())
               .status(HttpStatus.NOT_FOUND.value())
               .error(HttpStatus.NOT_FOUND.getReasonPhrase())
               .message(e.getMessage())
               .build();

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(responseDto);
    }
}

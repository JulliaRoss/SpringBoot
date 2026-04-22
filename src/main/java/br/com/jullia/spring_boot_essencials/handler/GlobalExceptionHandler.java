package br.com.jullia.spring_boot_essencials.handler;

import br.com.jullia.spring_boot_essencials.exception.NotFoundEception;
import br.com.jullia.spring_boot_essencials.exception.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundEception.class)
    public ResponseEntity<ErrorResponse> handleNotFoundEception(NotFoundEception ex){
        ErrorResponse response = ErrorResponse.builder()
                .message(ex.getMessage())
                .status(HttpStatus.NOT_FOUND.value())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);

    }
}

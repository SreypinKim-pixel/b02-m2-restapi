package kh.edu.istad.restapi.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e) {
          RestErrorResponse response = RestErrorResponse.builder()
                  .message("Business Logic Error, Please Check")
                  .status(e.getStatusCode().value()).timestamp(LocalDateTime.now())
                  .details(e.getReason())
                  .build();
        return ResponseEntity.status(e.getStatusCode()).body(response);
    }
}

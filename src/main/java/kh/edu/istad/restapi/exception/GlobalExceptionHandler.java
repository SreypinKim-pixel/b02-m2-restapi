package kh.edu.istad.restapi.exception;

//import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

//@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e) {
//        log.error("Response Status Exception");
//        log.error("Status {}", e.getStatusCode());
//        log.error("Status {}", e.getReason());
        Map<String, Object>  body = new HashMap<>();
        body.put("message", e.getReason());
        body.put("status", e.getStatusCode().value());
        body.put("Timestamp", System.currentTimeMillis());

        return ResponseEntity.status(e.getStatusCode())
                .body(body);
}


}

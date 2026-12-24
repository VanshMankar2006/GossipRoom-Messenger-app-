package in.Shivansh.WhatsApp.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestControllerAdvice
public class ApiError {

    @ExceptionHandler(ResponseStatusException.class)
    ResponseEntity<?> ResponseStatusException(ResponseStatusException e){

        return ResponseEntity
                .status(e.getStatusCode())
                .body(Map.of("error", e.getMessage()));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    ResponseEntity<?> conflict(DataIntegrityViolationException e){

        return ResponseEntity
                .status(409)
                .body(Map.of("error",e.getMessage()));
    }
}

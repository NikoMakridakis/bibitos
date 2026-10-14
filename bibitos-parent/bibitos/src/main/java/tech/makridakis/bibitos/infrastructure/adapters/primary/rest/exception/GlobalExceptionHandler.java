package tech.makridakis.bibitos.infrastructure.adapters.primary.rest.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Integer BODY_MALFORMED = 499;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorDTO> handleException(MethodArgumentNotValidException exception) {
        ApiErrorDTO apiError = ApiErrorDTO.builder().statusCode(BODY_MALFORMED).message(exception.getMessage()).build();
        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }
}

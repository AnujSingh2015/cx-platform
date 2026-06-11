package com.facient.cx.auth.utils.exception;

import com.facient.cx.auth.model.response.ErrorResponse;
import com.facient.cx.auth.utils.constants.AppConstants;
import io.jsonwebtoken.ExpiredJwtException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<?> handleExpiredJwt(ExpiredJwtException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of(AppConstants.STATUS, HttpStatus.UNAUTHORIZED.value(),
                        AppConstants.MESSAGE, AppConstants.JWT_TOKEN_EXPIRED
                ));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(HttpStatus.NOT_FOUND.value(),ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        // This line forces the console to print the exact class and line number throwing the error
        LOGGER.error("Global unexpected error occurred: ", ex);
        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                AppConstants.SOMETHING_WENT_WRONG
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public static class UserNotFoundException extends RuntimeException {
        public UserNotFoundException(String username) {

            super(AppConstants.USER_NOT_FOUND + username);
        }
    }

    public static class AccessDeniedException extends RuntimeException {
        public AccessDeniedException(String msg) {

            super(msg);
        }
    }
}

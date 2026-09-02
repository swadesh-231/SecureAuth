package com.secureauth.exception;

import com.secureauth.exception.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> myMethodArgumentNotValidExceptionHandler(MethodArgumentNotValidException e,
                                                                               HttpServletRequest request) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getAllErrors().forEach((error) -> {
            String errorMessage = error.getDefaultMessage();
            String fieldName = ((FieldError) error).getField();
            errors.put(fieldName, errorMessage);
        });
        return build(HttpStatus.BAD_REQUEST, "VALIDATION_FAILED", "Validation failed", request, errors);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse> myConstraintViolationExceptionHandler(ConstraintViolationException e,
                                                                            HttpServletRequest request) {
        Map<String, String> errors = new HashMap<>();
        e.getConstraintViolations().forEach((violation) ->
                errors.put(violation.getPropertyPath().toString(), violation.getMessage()));
        return build(HttpStatus.BAD_REQUEST, "VALIDATION_FAILED", "Validation failed", request, errors);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse> myHttpMessageNotReadableExceptionHandler(HttpMessageNotReadableException e,
                                                                               HttpServletRequest request) {
        return build(HttpStatus.BAD_REQUEST, "MALFORMED_REQUEST", "Malformed or unreadable request body", request);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> myResourceNotFoundException(ResourceNotFoundException e,
                                                                   HttpServletRequest request) {
        return build(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", e.getMessage(), request);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiResponse> myUserNotFoundException(UserNotFoundException e,
                                                               HttpServletRequest request) {
        return build(HttpStatus.NOT_FOUND, "USER_NOT_FOUND", e.getMessage(), request);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ApiResponse> myEmailAlreadyExistsException(EmailAlreadyExistsException e,
                                                                     HttpServletRequest request) {
        return build(HttpStatus.CONFLICT, "EMAIL_ALREADY_EXISTS", e.getMessage(), request);
    }

    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<ApiResponse> myUsernameAlreadyExistsException(UsernameAlreadyExistsException e,
                                                                        HttpServletRequest request) {
        return build(HttpStatus.CONFLICT, "USERNAME_ALREADY_EXISTS", e.getMessage(), request);
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<ApiResponse> myResourceAlreadyExistsException(ResourceAlreadyExistsException e,
                                                                        HttpServletRequest request) {
        return build(HttpStatus.CONFLICT, "RESOURCE_ALREADY_EXISTS", e.getMessage(), request);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse> myDataIntegrityViolationException(DataIntegrityViolationException e,
                                                                         HttpServletRequest request) {
        return build(HttpStatus.CONFLICT, "DATA_INTEGRITY_VIOLATION",
                "The request conflicts with an existing record", request);
    }

    @ExceptionHandler({InvalidCredentialsException.class, BadCredentialsException.class})
    public ResponseEntity<ApiResponse> myInvalidCredentialsException(RuntimeException e,
                                                                     HttpServletRequest request) {
        return build(HttpStatus.UNAUTHORIZED, "INVALID_CREDENTIALS", "Invalid username or password", request);
    }

    @ExceptionHandler(TokenExpiredException.class)
    public ResponseEntity<ApiResponse> myTokenExpiredException(TokenExpiredException e,
                                                               HttpServletRequest request) {
        return build(HttpStatus.UNAUTHORIZED, "TOKEN_EXPIRED", e.getMessage(), request);
    }

    @ExceptionHandler(InvalidTokenException.class)
    public ResponseEntity<ApiResponse> myInvalidTokenException(InvalidTokenException e,
                                                               HttpServletRequest request) {
        return build(HttpStatus.UNAUTHORIZED, "INVALID_TOKEN", e.getMessage(), request);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse> myUnauthorizedException(UnauthorizedException e,
                                                               HttpServletRequest request) {
        return build(HttpStatus.UNAUTHORIZED, "UNAUTHORIZED", e.getMessage(), request);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse> myAuthenticationException(AuthenticationException e,
                                                                 HttpServletRequest request) {
        return build(HttpStatus.UNAUTHORIZED, "AUTHENTICATION_FAILED", "Authentication failed", request);
    }

    @ExceptionHandler(AccountLockedException.class)
    public ResponseEntity<ApiResponse> myAccountLockedException(AccountLockedException e,
                                                                HttpServletRequest request) {
        return build(HttpStatus.LOCKED, "ACCOUNT_LOCKED", e.getMessage(), request);
    }

    @ExceptionHandler(AccountDisabledException.class)
    public ResponseEntity<ApiResponse> myAccountDisabledException(AccountDisabledException e,
                                                                  HttpServletRequest request) {
        return build(HttpStatus.FORBIDDEN, "ACCOUNT_DISABLED", e.getMessage(), request);
    }

    @ExceptionHandler(EmailNotVerifiedException.class)
    public ResponseEntity<ApiResponse> myEmailNotVerifiedException(EmailNotVerifiedException e,
                                                                   HttpServletRequest request) {
        return build(HttpStatus.FORBIDDEN, "EMAIL_NOT_VERIFIED", e.getMessage(), request);
    }

    @ExceptionHandler({ForbiddenException.class, AccessDeniedException.class})
    public ResponseEntity<ApiResponse> myAccessDeniedException(RuntimeException e,
                                                               HttpServletRequest request) {
        return build(HttpStatus.FORBIDDEN, "ACCESS_DENIED",
                "You do not have permission to perform this action", request);
    }

    @ExceptionHandler(PasswordMismatchException.class)
    public ResponseEntity<ApiResponse> myPasswordMismatchException(PasswordMismatchException e,
                                                                   HttpServletRequest request) {
        return build(HttpStatus.BAD_REQUEST, "PASSWORD_MISMATCH", e.getMessage(), request);
    }

    @ExceptionHandler(TooManyRequestsException.class)
    public ResponseEntity<ApiResponse> myTooManyRequestsException(TooManyRequestsException e,
                                                                  HttpServletRequest request) {
        return build(HttpStatus.TOO_MANY_REQUESTS, "TOO_MANY_REQUESTS", e.getMessage(), request);
    }

    @ExceptionHandler(APIException.class)
    public ResponseEntity<ApiResponse> myAPIException(APIException e, HttpServletRequest request) {
        return build(HttpStatus.BAD_REQUEST, "API_ERROR", e.getMessage(), request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> myGenericException(Exception e, HttpServletRequest request) {
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR",
                "Something went wrong. Please try again later", request);
    }

    private ResponseEntity<ApiResponse> build(HttpStatus status, String errorCode, String message,
                                              HttpServletRequest request) {
        return build(status, errorCode, message, request, null);
    }

    private ResponseEntity<ApiResponse> build(HttpStatus status, String errorCode, String message,
                                              HttpServletRequest request, Map<String, String> errors) {
        ApiResponse apiResponse = ApiResponse.failure(message)
                .statusCode(status.value())
                .errorCode(errorCode)
                .path(request.getRequestURI())
                .errors(errors)
                .build();
        return new ResponseEntity<>(apiResponse, status);
    }
}

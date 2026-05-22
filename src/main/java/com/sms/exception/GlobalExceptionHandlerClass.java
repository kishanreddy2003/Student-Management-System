package com.sms.exception;

import com.sms.dto.ErrorDto;
import jakarta.servlet.http.HttpServletRequest;
import org.jspecify.annotations.Nullable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandlerClass {

//    private static final Map<String, String> FIELD_MAP = Map.of(
//            "email", "Email",
//            "phone_number", "Phone Number",
//            "student_code", "Student Code"
//    );

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationException(MethodArgumentNotValidException ex,HttpServletRequest request) {
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .toList();

        ErrorDto dto = new ErrorDto();
        dto.setMessage(ex.getMessage());
        dto.setError("Validation Error");
        dto.setPath(request.getRequestURI());
        dto.setStatus(HttpStatus.BAD_REQUEST.value());
        dto.setValidationErrors(errors);
        dto.setTimestamp(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> handleResourceNotFoundException(ResourceNotFoundException e, HttpServletRequest request) {
        ErrorDto dto = new ErrorDto();
        dto.setMessage(e.getMessage());
        dto.setError("Resource Not Found");
        dto.setPath(request.getRequestURI());
        dto.setStatus(HttpStatus.NOT_FOUND.value());
        dto.setTimestamp(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(dto);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<?> handleUnauthorizedException(UnauthorizedException e, HttpServletRequest request) {
        ErrorDto dto = new ErrorDto();
        dto.setMessage(e.getMessage());
        dto.setError("Resource Not Found");
        dto.setPath(request.getRequestURI());
        dto.setStatus(HttpStatus.UNAUTHORIZED.value());
        dto.setTimestamp(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(dto);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<?> handleDuplicateResource(
            DuplicateResourceException ex){

        Map<String,Object> error = new HashMap<>();

        error.put("timestamp",
                LocalDateTime.now().toString());

        error.put("status",409);

        error.put("error","Conflict");

        error.put("message",ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(error);
    }
}

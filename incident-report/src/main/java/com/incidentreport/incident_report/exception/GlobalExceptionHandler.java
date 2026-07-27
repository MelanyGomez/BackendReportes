package com.incidentreport.incident_report.exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    //404 recurso no encontrado
    @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ApiError>handleNotFound(ResourceNotFoundException ex){
            ApiError error = new ApiError(false,HttpStatus.NOT_FOUND.value(),ex.getMessage());
            return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);

    }
    //400 problemas de valdacion
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError>handleValidation(MethodArgumentNotValidException ex){
        Map<String,String> errors = new HashMap();
        for(FieldError fieldError : ex.getBindingResult().getFieldErrors()){
            errors.put(fieldError.getField(),fieldError.getDefaultMessage());
        }
        ApiError error = new ApiError(
                false,
                HttpStatus.BAD_REQUEST.value(),
                "Datos invalidos",
                errors
        );
        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }
    //Validaciones @RequestParam
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiError> handleConstraint(
            ConstraintViolationException ex){
        ApiError error = new ApiError(false, HttpStatus.BAD_REQUEST.value(), ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
    //Acceso denegado
    @ExceptionHandler(AuthorizationDeniedException.class)
    public  ResponseEntity<ApiError> handleForbidden(
            AuthorizationDeniedException ex){
        ApiError error = new ApiError(false,
                HttpStatus.FORBIDDEN.value(), "No tienes los permisos para realizar esta accion");
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }
    //Error 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneral(
            Exception ex
    ){
        ApiError error = new ApiError(
                false,
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(
                error,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}

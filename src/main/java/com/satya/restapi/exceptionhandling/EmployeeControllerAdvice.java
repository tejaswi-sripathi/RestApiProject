package com.satya.restapi.exceptionhandling;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class EmployeeControllerAdvice {

    // Handle EmployeeNotFoundException
    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<APIErrorResponse> handleEmployeeNotFound(EmployeeNotFoundException ex) 
    {
        APIErrorResponse apiErrorResponse = new APIErrorResponse();
         apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
         apiErrorResponse.setMessage(ex.getMessage());
         apiErrorResponse.setDateTime(LocalDateTime.now());
           
            
        return  ResponseEntity.status(HttpStatus.NOT_FOUND)
        		               .header("error info", "the employee with id  not found")
        		               .body(apiErrorResponse);
    }
    @ExceptionHandler(IllegalDeptArgumentException.class)
    public ResponseEntity<APIErrorResponse> handleIllegalArgument(IllegalDeptArgumentException ie)
    {
    	APIErrorResponse error = new APIErrorResponse();
        error.setStatusCode(HttpStatus.BAD_REQUEST.value());
        error.setMessage(ie.getMessage());
        error.setDateTime(LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	               .header("error info", "the department is not avilable")
	               .body(error);
    }
    @ExceptionHandler(IllegalGenderArgumentException.class)
    public ResponseEntity<APIErrorResponse> handleIllegalArguments(IllegalGenderArgumentException ge)
    {
    	APIErrorResponse error = new APIErrorResponse();
        error.setStatusCode(HttpStatus.BAD_REQUEST.value());
        error.setMessage(ge.getMessage());
        error.setDateTime(LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	               .header("error info", "the department is not avilable")
	               .body(error);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException mx) {
    	
    	Map<String, String> errors = new HashMap<>();

        // Collect field-specific errors
        mx.getBindingResult().getFieldErrors().forEach(error -> {
          String fieldName = ((FieldError)error).getField();
          String message = error.getDefaultMessage();
          errors.put(fieldName, message);    
        });

      
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	               .header("error info", "the department is not avilable")
	               .body(errors);
    }
    
}

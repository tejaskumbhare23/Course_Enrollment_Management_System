package com.nebula.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//exception
@RestControllerAdvice 
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<com.nebula.exception.ErrorResponse> handle(Exception e) {
		com.nebula.exception.ErrorResponse resp=new com.nebula.exception.ErrorResponse();
		resp.setMsg(e.getMessage());
		return new ResponseEntity<com.nebula.exception.ErrorResponse>(resp,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(DuplicateEnrollmentException.class)
	public ResponseEntity<com.nebula.exception.ErrorResponse> handleDuplicate(Exception e) {
		com.nebula.exception.ErrorResponse resp=new com.nebula.exception.ErrorResponse();
		resp.setMsg(e.getMessage());
		return new ResponseEntity<com.nebula.exception.ErrorResponse>(resp,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidation(
	        MethodArgumentNotValidException e) {

	    Map<String, String> errors = new HashMap<>();

	    for (FieldError er : e.getBindingResult().getFieldErrors()) {

	        errors.put(er.getField(), er.getDefaultMessage());

	    }

	    return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	}
}
